---
name: api-integration
description: Planeja, implementa e valida integração HTTP com mocks contratuais sob aprovação.
---
Leia contrato e divergências. Investigue serviços, environment, interceptors e autorização existentes. Reutilize HttpClient e padrões SIACC; se URL desconhecida, isole configuração e não invente host. Planeje DTO de transporte e mapper quando necessário, store conforme necessidade, fonte HTTP e mock com seleção explícita restrita a desenvolvimento/testes. Nunca fallback silencioso nem mock em produção. Teste método, URL relativa, parâmetros, payload, erros, cancelamento e regressões com HttpTestingController ou padrão equivalente existente. Download binário: observe response, blob, nome seguro do header ou fallback aprovado, revogue object URL; trate erros Blob sem expor stack. Não gere CNAB no frontend. A6 somente em ambiente autorizado e sem mutações não aprovadas. Respeite gates e 80% por arquivo.
