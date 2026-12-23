import { ValidacaoConsolidadosResult } from './retorno-consolidado.contracts';
import { ModeloConsolidado } from './retorno-consolidado.model';
import { ConsolidadoConsultaDto } from './retorno-consolidado-dto.model';

const HAS_OWN = (value: object, key: string): boolean =>
  Object.prototype.hasOwnProperty.call(value, key);

function validarCalendarioLocal(value: string): boolean {
  if (!/^([0-9]{4})-([0-9]{2})-([0-9]{2})$/.test(value)) {
    return false;
  }
  const [anoTexto, mesTexto, diaTexto] = value.split('-');
  const ano = Number(anoTexto);
  const mes = Number(mesTexto);
  const dia = Number(diaTexto);
  if (ano < 1 || ano > 9999 || mes < 1 || mes > 12 || dia < 1) {
    return false;
  }
  const diasDoMes = [31, ((ano % 4 === 0 && ano % 100 !== 0) || ano % 400 === 0) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31];
  return dia <= diasDoMes[mes - 1];
}

export function validarDataConsulta(value: unknown): value is string {
  return typeof value === 'string' && validarCalendarioLocal(value);
}

export function validarIdConsolidado(value: unknown): value is number {
  return typeof value === 'number'
    && Number.isSafeInteger(value)
    && value > 0;
}

function validarHora(value: string): boolean {
  const match = /^([0-9]{2}):([0-9]{2})(?::([0-9]{2})(?:\.([0-9]{1,9}))?)?$/.exec(value);
  if (!match) {
    return false;
  }
  const hora = Number(match[1]);
  const minuto = Number(match[2]);
  const segundo = match[3] === undefined ? 0 : Number(match[3]);
  return hora <= 23 && minuto <= 59 && segundo <= 59;
}

export function validarLocalTime(value: unknown): value is string {
  return typeof value === 'string' && validarHora(value);
}

export function validarLocalDateTime(value: unknown): value is string {
  if (typeof value !== 'string') {
    return false;
  }
  const partes = value.split('T');
  return partes.length === 2
    && validarCalendarioLocal(partes[0])
    && validarHora(partes[1]);
}

function validarTextoOpcional(value: unknown): { valido: true; data: string | null } | { valido: false } {
  if (value === undefined) {
    return { valido: false };
  }
  if (value === null) {
    return { valido: true, data: null };
  }
  if (typeof value !== 'string') {
    return { valido: false };
  }
  if (value.trim().length === 0) {
    return { valido: true, data: null };
  }
  return { valido: true, data: value };
}

export function validarPayloadConsolidados(value: unknown): ValidacaoConsolidadosResult {
  if (!Array.isArray(value)) {
    return {
      type: 'invalid',
      error: { kind: 'contract', reason: 'payload' }
    };
  }

  const ids = new Set<number>();
  const dados: ModeloConsolidado[] = [];

  for (let index = 0; index < value.length; index += 1) {
    const registro = value[index];
    if (typeof registro !== 'object' || registro === null || Array.isArray(registro)) {
      return {
        type: 'invalid',
        error: { kind: 'contract', reason: 'record', index }
      };
    }
    const registroRecord = Object.fromEntries(Object.entries(registro));

    if (!HAS_OWN(registro, 'id') || !validarIdConsolidado(registroRecord['id'])) {
      return {
        type: 'invalid',
        error: { kind: 'contract', reason: 'field', index, field: 'id' }
      };
    }
    const id = registroRecord['id'];
    if (typeof id !== 'number') {
      return {
        type: 'invalid',
        error: { kind: 'contract', reason: 'field', index, field: 'id' }
      };
    }
    if (ids.has(id)) {
      return {
        type: 'invalid',
        error: { kind: 'contract', reason: 'duplicate-id', index, field: 'id' }
      };
    }
    ids.add(id);

    if (!HAS_OWN(registro, 'nomeArquivo')) {
      return {
        type: 'invalid',
        error: { kind: 'contract', reason: 'field', index, field: 'nomeArquivo' }
      };
    }
    const nomeArquivoValue = registroRecord['nomeArquivo'];
    const nomeArquivo = validarTextoOpcional(nomeArquivoValue);
    if (!nomeArquivo.valido) {
      return {
        type: 'invalid',
        error: { kind: 'contract', reason: 'field', index, field: 'nomeArquivo' }
      };
    }

    let tipoArquivo: string | null = null;
    let situacao: string | null = null;
    let dataHoraProcessamento: string | null = null;
    let dataHoraSituacao: string | null = null;
    let convenio: number | null = null;
    let sequencial: number | null = null;

    if (HAS_OWN(registro, 'tipoArquivo')) {
      const resultado = validarTextoOpcional(registroRecord['tipoArquivo']);
      if (!resultado.valido) {
        return { type: 'invalid', error: { kind: 'contract', reason: 'field', index, field: 'tipoArquivo' } };
      }
      tipoArquivo = resultado.data;
    }
    if (HAS_OWN(registro, 'situacao')) {
      const resultado = validarTextoOpcional(registroRecord['situacao']);
      if (!resultado.valido) {
        return { type: 'invalid', error: { kind: 'contract', reason: 'field', index, field: 'situacao' } };
      }
      situacao = resultado.data;
    }

    if (HAS_OWN(registro, 'dataHoraProcessamento')) {
      const temporal = registroRecord['dataHoraProcessamento'];
      if (temporal === null) {
        dataHoraProcessamento = null;
      } else if (typeof temporal === 'string' && validarLocalDateTime(temporal)) {
        dataHoraProcessamento = temporal;
      } else {
        return { type: 'invalid', error: { kind: 'contract', reason: 'field', index, field: 'dataHoraProcessamento' } };
      }
    }
    if (HAS_OWN(registro, 'dataHoraSituacao')) {
      const temporal = registroRecord['dataHoraSituacao'];
      if (temporal === null) {
        dataHoraSituacao = null;
      } else if (typeof temporal === 'string' && validarLocalTime(temporal)) {
        dataHoraSituacao = temporal;
      } else {
        return { type: 'invalid', error: { kind: 'contract', reason: 'field', index, field: 'dataHoraSituacao' } };
      }
    }

    if (HAS_OWN(registro, 'convenio')) {
      const valor = registroRecord['convenio'];
      if (valor === null) {
        convenio = null;
      } else if (typeof valor === 'number' && Number.isSafeInteger(valor)) {
        convenio = valor;
      } else {
        return { type: 'invalid', error: { kind: 'contract', reason: 'field', index, field: 'convenio' } };
      }
    }
    if (HAS_OWN(registro, 'sequencial')) {
      const valor = registroRecord['sequencial'];
      if (valor === null) {
        sequencial = null;
      } else if (typeof valor === 'number'
        && Number.isSafeInteger(valor)
        && valor >= -2147483648
        && valor <= 2147483647) {
        sequencial = valor;
      } else {
        return { type: 'invalid', error: { kind: 'contract', reason: 'field', index, field: 'sequencial' } };
      }
    }

    const dto: ConsolidadoConsultaDto = {
      id,
      nomeArquivo: nomeArquivo.data,
      tipoArquivo,
      situacao,
      dataHoraProcessamento,
      dataHoraSituacao,
      convenio,
      sequencial
    };

    dados.push({
      id: dto.id,
      nomeArquivo: dto.nomeArquivo,
      tipoArquivo: dto.tipoArquivo ?? null,
      situacao: dto.situacao ?? null,
      dataHoraProcessamento: dto.dataHoraProcessamento ?? null,
      dataHoraSituacao: dto.dataHoraSituacao ?? null,
      convenio: dto.convenio ?? null,
      sequencial: dto.sequencial ?? null
    });
  }

  return { type: 'valid', data: dados };
}
