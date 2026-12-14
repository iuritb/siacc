package br.gov.caixa.siacc.pix.suporte.exception;

import br.gov.caixa.siacc.pix.suporte.client.dto.ResponseDTO;
import br.gov.caixa.siacc.pix.suporte.helper.StringUtil;
import jakarta.ws.rs.core.Response;
import lombok.Builder;
import lombok.Getter;

import java.io.Serial;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletionException;

@Getter
public class SiaccException extends RuntimeException {

	@Serial
    private static final long serialVersionUID = -2486312948391884546L;
	private Response.Status status;
	private List<String> descricao;
	private List<String> stack;
	private transient Object causa;

	@Builder
	protected SiaccException(Response.Status status, String mensagem, String descricao, List<String> descricoes,
			Exception exception, List<String> stack, Object causa) {
		super(mensagem, exception);
		this.status = status;

		if (!Objects.isNull(descricao) || !Objects.isNull(descricoes)) {
			this.descricao = new ArrayList<>();

			if (!Objects.isNull(descricao))
				this.descricao.add(descricao);

			if (!Objects.isNull(descricoes))
				this.descricao.addAll(descricoes);
		}

		this.stack = stack;
		this.causa = causa;
	}

	public static SiaccDynamicExceptionBuilder builder() {
		return new SiaccDynamicExceptionBuilder();
	}

	public static class SiaccDynamicExceptionBuilder extends SiaccExceptionBuilder {

		public SiaccDynamicExceptionBuilder status(Response.Status status) {
			super.status(status);
			return this;
		}

		public SiaccDynamicExceptionBuilder mensagem(String mensagem) {
			if (!Objects.isNull(mensagem)) {
				super.mensagem(mensagem.replace(": {}", "").replace("{}", "").trim());
			} else {
				super.mensagem(null);
			}
			return this;
		}

		public SiaccDynamicExceptionBuilder mensagem(String mensagem, Object... parametros) {
			super.mensagem(StringUtil.format(mensagem, parametros));
			return this;
		}

		public SiaccDynamicExceptionBuilder descricao(String descricao) {
			if (!Objects.isNull(descricao)) {
				super.descricao(descricao.replace(": {}", "").replace("{}", "").trim());
			} else {
				super.descricao(null);
			}			
			return this;
		}

		public SiaccDynamicExceptionBuilder descricao(String descricao, Object... parametros) {
			super.descricao(StringUtil.format(descricao, parametros));
			return this;
		}

		public SiaccDynamicExceptionBuilder descricao(List<String> descricao) {
			super.descricoes(descricao);
			return this;
		}

		public SiaccDynamicExceptionBuilder exception(Exception exception) {
			super.exception(exception);
			return this;
		}

		public SiaccDynamicExceptionBuilder stack(List<String> stack) {
			super.stack(stack);
			return this;
		}

		public SiaccDynamicExceptionBuilder causa(Object causa) {
			super.causa(causa);
			return this;
		}
	}

	public Response.Status getStatus() {
		if (Objects.isNull(status))
			status = Response.Status.INTERNAL_SERVER_ERROR;
		return status;
	}

	public ResponseDTO getError() {

		if (Objects.isNull(stack)) {
			stack = getStack(this);
		}

		if (stack.isEmpty()) {
			stack = null;
		}

        return ResponseDTO.builder().mensagem(this.getMessage()).descricao(descricao).stack(stack)
                .causa(causa).build();
	}

	private List<String> getStack(Throwable e) {

		final List<String> result = new ArrayList<>();

		if (Objects.isNull(e))
			return result;

		if (e != this) {
			result.add("Causado por: ");
			result.add(e.getMessage());

			final List<String> errorList = processSiaccException(e);
			if (!errorList.isEmpty()) {
				result.addAll(errorList);
			}
		}

		if (!(e instanceof CompletionException)) {
			final List<String> stackList = processStack(e.getStackTrace());
			result.addAll(stackList);
		}

		Throwable cause = e.getCause();
		final List<String> causeList = getStack(cause);
		result.addAll(causeList);

		return result;
	}

	private List<String> processSiaccException(Throwable cause) {
		final List<String> result = new ArrayList<>();

		if (!Objects.isNull(cause) && cause instanceof SiaccException siaccExceptionCause) {
            List<String> descricoes = siaccExceptionCause.getDescricao();
			if (!Objects.isNull(descricoes) && !descricoes.isEmpty()) {
				result.add("Descrição: ");
				for (String item : descricoes) {
					result.add("- " + item);
				}
			}

			List<String> astack = siaccExceptionCause.getStack();
			if (!Objects.isNull(astack)) {
				result.add("Erro: ");
				result.addAll(astack);
			}
		}
		return result;
	}

	private List<String> processStack(StackTraceElement[] e) {
		final List<String> result = new ArrayList<>();
		if (!Objects.isNull(e)) {
			for (StackTraceElement item : e) {
				if (!Objects.isNull(item.getFileName()) && item.getLineNumber() > 0) {
					String record = parserStack(item);
					result.add(record);
				}
			}
		}
		return result;
	}

	private String parserStack(StackTraceElement record) {
		final StringBuilder appender = new StringBuilder();
		appender.append("   at ");
		appender.append(record.getClassName());
		appender.append(".");
		appender.append(record.getMethodName());
		appender.append("(");
		if (record.isNativeMethod()) {
			appender.append("Native Method");
		} else {
			appender.append(record.getFileName());
			appender.append(":");
			appender.append(record.getLineNumber());
		}
		appender.append(")");

		return appender.toString();
	}

}
