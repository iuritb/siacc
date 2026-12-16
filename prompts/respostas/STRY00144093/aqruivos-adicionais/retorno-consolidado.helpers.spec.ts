import {
  validarDataConsulta,
  validarIdConsolidado,
  validarLocalDateTime,
  validarLocalTime,
  validarPayloadConsolidados
} from './retorno-consolidado.helpers';

function registroCompleto(overrides: Record<string, unknown> = {}): Record<string, unknown> {
  return Object.assign({
    id: 1,
    nomeArquivo: 'retorno-750.txt',
    tipoArquivo: 'CNAB-750',
    situacao: 'RETORNADO',
    dataHoraProcessamento: '2026-12-15T10:20:30.123',
    dataHoraSituacao: '10:20:30.123',
    convenio: 123,
    sequencial: 7
  }, overrides);
}

describe('H01', () => {
  it('valida dois registros completos e preserva a ordem', () => {
    const resultado = validarPayloadConsolidados([
      registroCompleto({ id: 2 }),
      registroCompleto({ id: 1, tipoArquivo: 'CNAB-150' })
    ]);
    expect(resultado.type).toBe('valid');
    if (resultado.type === 'valid') {
      expect(resultado.data.map(item => item.id)).toEqual([2, 1]);
      expect(Object.keys(resultado.data[0])).toEqual([
        'id', 'nomeArquivo', 'tipoArquivo', 'situacao',
        'dataHoraProcessamento', 'dataHoraSituacao', 'convenio', 'sequencial'
      ]);
    }
  });
});

describe('H02', () => {
  it('aceita array vazio como valid com data []', () => {
    expect(validarPayloadConsolidados([])).toEqual({ type: 'valid', data: [] });
  });
});

describe('H03', () => {
  it.each([null, undefined, {}, 'texto', 1, [null], [[]], [42]])(
    'rejeita payload ou registro invalido: %p',
    value => expect(validarPayloadConsolidados(value).type).toBe('invalid')
  );
});

describe('H04', () => {
  it('preserva nomeArquivo nao branco integralmente', () => {
    const resultado = validarPayloadConsolidados([registroCompleto({ nomeArquivo: '  retorno 750.txt  ' })]);
    expect(resultado.type).toBe('valid');
    if (resultado.type === 'valid') {
      expect(resultado.data[0].nomeArquivo).toBe('  retorno 750.txt  ');
    }
  });
});

describe('H05', () => {
  it.each([null, '', '   '])('normaliza nomeArquivo %p para null', nomeArquivo => {
    const resultado = validarPayloadConsolidados([registroCompleto({ nomeArquivo })]);
    expect(resultado.type).toBe('valid');
    if (resultado.type === 'valid') {
      expect(resultado.data[0].nomeArquivo).toBeNull();
    }
  });
});

describe('H06', () => {
  it('rejeita propriedade propria com undefined', () => {
    const registro = registroCompleto({ nomeArquivo: undefined });
    expect(Object.prototype.hasOwnProperty.call(registro, 'nomeArquivo')).toBe(true);
    expect(validarPayloadConsolidados([registro]).type).toBe('invalid');
  });
  it('rejeita propriedade ausente', () => {
    const registro = Object.fromEntries(
      Object.entries(registroCompleto()).filter(([key]) => key !== 'nomeArquivo')
    );
    expect(validarPayloadConsolidados([registro]).type).toBe('invalid');
  });
  it.each([7, {}, false])('rejeita nomeArquivo invalido: %p', nomeArquivo => {
    const registro = registroCompleto({ nomeArquivo });
    expect(validarPayloadConsolidados([registro]).type).toBe('invalid');
  });
});

describe('H07', () => {
  it.each(['2024-02-29', '2000-02-29', '2026-12-15', '0001-01-01', '9999-12-31'])(
    'aceita data valida %s',
    value => expect(validarDataConsulta(value)).toBe(true)
  );
  it.each(['1900-02-29', '2026-02-29', '2026-04-31', '2026-00-10', '2026-13-10', '2026-01-00', '0000-01-01', '10000-01-01', '15/12/2026', ' 2026-12-15', null, 20261215])(
    'rejeita data invalida %p',
    value => expect(validarDataConsulta(value)).toBe(false)
  );
});

describe('H08', () => {
  it.each([
    '2026-12-15T10:20',
    '2026-12-15T10:20:30',
    '2026-12-15T10:20:30.1',
    '2026-12-15T10:20:30.123456789'
  ])('aceita LocalDateTime %s', value => expect(validarLocalDateTime(value)).toBe(true));
  it.each([
    '2026-12-15', '2026-12-15T24:00', '2026-12-15T10:60',
    '2026-12-15T10:20:60', '2026-12-15T10:20.123',
    '2026-12-15T10:20:30.1234567890', '2026-12-15T10:20Z',
    '2026-12-15T10:20+03:00', '', ' ', null, 1
  ])('rejeita LocalDateTime invalido %p', value => expect(validarLocalDateTime(value)).toBe(false));
  it('normaliza campos temporais ausentes e null', () => {
    const comNulos = registroCompleto({
      dataHoraProcessamento: null,
      dataHoraSituacao: null
    });
    expect(validarPayloadConsolidados([comNulos]).type).toBe('valid');

    const semTemporais = Object.fromEntries(
      Object.entries(registroCompleto()).filter(([key]) =>
        key !== 'dataHoraProcessamento' && key !== 'dataHoraSituacao'
      )
    );
    expect(validarPayloadConsolidados([semTemporais]).type).toBe('valid');
  });
  it('rejeita campos temporais com undefined explicito', () => {
    expect(validarPayloadConsolidados([registroCompleto({
      dataHoraProcessamento: undefined
    })]).type).toBe('invalid');
    expect(validarPayloadConsolidados([registroCompleto({
      dataHoraSituacao: undefined
    })]).type).toBe('invalid');
  });
});

describe('H09', () => {
  it.each(['00:00', '23:59:59', '10:20:30.1', '10:20:30.123456789'])(
    'aceita LocalTime %s',
    value => expect(validarLocalTime(value)).toBe(true)
  );
  it.each([
    '2026-12-15T10:20', '24:00', '10:60', '10:20:60',
    '10:20.123', '10:20:30.1234567890', '10:20Z',
    '10:20+03:00', '', ' ', null, 1, undefined
  ])('rejeita LocalTime invalido %p', value => expect(validarLocalTime(value)).toBe(false));
});

describe('H10', () => {
  it.each([1, Number.MAX_SAFE_INTEGER])('aceita id seguro positivo %p', value => {
    expect(validarIdConsolidado(value)).toBe(true);
  });
  it.each([0, -1, 1.5, NaN, Infinity, -Infinity, Number.MAX_SAFE_INTEGER + 1, '1', null, undefined])(
    'rejeita id invalido %p',
    value => expect(validarIdConsolidado(value)).toBe(false)
  );
});

describe('H11', () => {
  it('rejeita integralmente ids duplicados', () => {
    const resultado = validarPayloadConsolidados([
      registroCompleto({ id: 1 }),
      registroCompleto({ id: 1 })
    ]);
    expect(resultado).toEqual({
      type: 'invalid',
      error: { kind: 'contract', reason: 'duplicate-id', index: 1, field: 'id' }
    });
  });
  it('rejeita o payload completo quando valido vem seguido de invalido', () => {
    expect(validarPayloadConsolidados([
      registroCompleto({ id: 1 }),
      registroCompleto({ id: 0 })
    ]).type).toBe('invalid');
  });
  it('rejeita o payload completo quando invalido vem seguido de valido', () => {
    expect(validarPayloadConsolidados([
      registroCompleto({ id: 0 }),
      registroCompleto({ id: 1 })
    ]).type).toBe('invalid');
  });
});

describe('H12', () => {
  it.each([0, -1, Number.MAX_SAFE_INTEGER, null])('aceita convenio %p', convenio => {
    expect(validarPayloadConsolidados([registroCompleto({ convenio })]).type).toBe('valid');
  });
  it('aceita convenio ausente', () => {
    const registro = Object.fromEntries(
      Object.entries(registroCompleto()).filter(([key]) => key !== 'convenio')
    );
    expect(validarPayloadConsolidados([registro]).type).toBe('valid');
  });
  it.each([1.5, NaN, Infinity, -Infinity, Number.MAX_SAFE_INTEGER + 1, '123', undefined])(
    'rejeita convenio invalido %p',
    convenio => expect(validarPayloadConsolidados([registroCompleto({ convenio })]).type).toBe('invalid')
  );
});

describe('H13', () => {
  it.each([0, -1, 2147483647, -2147483648, null])('aceita sequencial %p', sequencial => {
    expect(validarPayloadConsolidados([registroCompleto({ sequencial })]).type).toBe('valid');
  });
  it('aceita sequencial ausente', () => {
    const registro = Object.fromEntries(
      Object.entries(registroCompleto()).filter(([key]) => key !== 'sequencial')
    );
    expect(validarPayloadConsolidados([registro]).type).toBe('valid');
  });
  it.each([2147483648, -2147483649, 1.5, NaN, Infinity, '7', undefined])(
    'rejeita sequencial invalido %p',
    sequencial => expect(validarPayloadConsolidados([registroCompleto({ sequencial })]).type).toBe('invalid')
  );
});

describe('H14', () => {
  it('preserva textos desconhecidos e normaliza ausentes/null/espacos', () => {
    const resultado = validarPayloadConsolidados([
      registroCompleto({ tipoArquivo: 'OUTRO', situacao: 'RETORNADO' }),
      registroCompleto({ id: 2, tipoArquivo: null, situacao: ' ' })
    ]);
    expect(resultado.type).toBe('valid');
    if (resultado.type === 'valid') {
      expect(resultado.data[0].tipoArquivo).toBe('OUTRO');
      expect(resultado.data[0].situacao).toBe('RETORNADO');
      expect(resultado.data[1].tipoArquivo).toBeNull();
      expect(resultado.data[1].situacao).toBeNull();
    }
  });
  it.each([7, false, {}])('rejeita texto opcional invalido %p', value => {
    expect(validarPayloadConsolidados([registroCompleto({ tipoArquivo: value })]).type).toBe('invalid');
  });
  it.each(['tipoArquivo', 'situacao'])('rejeita propriedade %s com undefined explicito', field => {
    const registro = registroCompleto({ [field]: undefined });
    expect(validarPayloadConsolidados([registro]).type).toBe('invalid');
  });
});

describe('H15', () => {
  it('ignora extras sem propagar ou permitir sobrescrita', () => {
    const resultado = validarPayloadConsolidados([
      registroCompleto({
        extra: 'ignorar',
        constructor: 'ignorar',
        __proto__: 'ignorar',
        sequencial: 8
      })
    ]);
    expect(resultado.type).toBe('valid');
    if (resultado.type === 'valid') {
      expect(Object.prototype.hasOwnProperty.call(resultado.data[0], 'extra')).toBe(false);
      expect(resultado.data[0].sequencial).toBe(8);
    }
  });

  it('descarta __proto__ proprio criado por JSON.parse sem propagar ou sobrescrever', () => {
    const entrada = JSON.parse(
      '{"id":1,"nomeArquivo":"retorno-750.txt","tipoArquivo":"CNAB-750","situacao":"RETORNADO","dataHoraProcessamento":"2026-12-15T10:20:30.123","dataHoraSituacao":"10:20:30.123","convenio":123,"sequencial":7,"extra":"ignorar","__proto__":"especial"}'
    ) as Record<string, unknown>;

    expect(Object.prototype.hasOwnProperty.call(entrada, '__proto__')).toBe(true);
    expect(entrada['extra']).toBe('ignorar');
    expect(entrada['sequencial']).toBe(7);

    const resultado = validarPayloadConsolidados([entrada]);

    expect(resultado.type).toBe('valid');
    if (resultado.type === 'valid') {
      expect(Object.keys(resultado.data[0])).toEqual([
        'id', 'nomeArquivo', 'tipoArquivo', 'situacao',
        'dataHoraProcessamento', 'dataHoraSituacao', 'convenio', 'sequencial'
      ]);
      expect(resultado.data[0]).toEqual({
        id: 1,
        nomeArquivo: 'retorno-750.txt',
        tipoArquivo: 'CNAB-750',
        situacao: 'RETORNADO',
        dataHoraProcessamento: '2026-12-15T10:20:30.123',
        dataHoraSituacao: '10:20:30.123',
        convenio: 123,
        sequencial: 7
      });
      expect(Object.prototype.hasOwnProperty.call(resultado.data[0], 'extra')).toBe(false);
      expect(Object.prototype.hasOwnProperty.call(resultado.data[0], '__proto__')).toBe(false);
    }
  });
});
