# Monitoramento de Máquinas Industriais



## Sobre o projeto



Aplicação desenvolvida em Java e Spring Boot para monitoramento de máquinas industriais da empresa fictícia CloudTech Solutions.



A API REST permite cadastrar máquinas, consultar informações e registrar dados de produção e consumo de energia.



## Tecnologias utilizadas



- Java 17

- Spring Boot

- Maven

- JUnit

- MockMvc

- Git e GitHub

- GitHub Actions

- Railway



## Funcionalidades



- Cadastro de máquinas industriais.

- Consulta de máquinas cadastradas.

- Atualização e exclusão de máquinas.

- Registro de dados de produção.

- Consulta de dados de produção.

- Verificação do status da aplicação.

- Consulta da versão da aplicação.



## Endpoints da API



| Método | Endpoint | Descrição |

|---|---|---|

| GET | `/` | Página inicial |

| GET | `/status` | Verifica se a aplicação está online |

| POST | `/maquinas/cadastro` | Cadastra uma máquina |

| GET | `/maquinas` | Lista as máquinas |

| GET | `/maquinas/{id}` | Consulta uma máquina |

| PUT | `/maquinas/{id}` | Atualiza uma máquina |

| DELETE | `/maquinas/{id}` | Exclui uma máquina |

| POST | `/producao` | Registra dados de produção |

| GET | `/producao` | Consulta dados de produção |

| GET | `/versao` | Consulta a versão da aplicação |



## Dados da máquina



Uma máquina possui os seguintes campos:



- ID

- Nome

- Tipo

- Setor

- Status de funcionamento



## Dados de produção



Os registros de produção possuem:



- ID da máquina

- Consumo de energia em kW

- Horário de acionamento

- Quantidade de peças produzidas



## Como executar o projeto localmente



1. Clone o repositório:



```bash

git clone https://github.com/oliveiramaicon407-ux/Cadastro_de_maquinas.git

```



2. Entre na pasta do projeto:



```bash

cd Cadastro_de_maquinas

```



3. Execute a aplicação:



```bash

./mvnw spring-boot:run

```



No Windows PowerShell, utilize:



```powershell

.\mvnw.cmd spring-boot:run

```



## Testes automatizados



Os testes automatizados utilizam JUnit e MockMvc para verificar o funcionamento da aplicação e as respostas dos endpoints.



Para executar os testes:



```powershell

.\mvnw.cmd clean test

```



Para compilar e gerar o arquivo JAR:



```powershell

.\mvnw.cmd clean package

```



## Integração Contínua (CI)



O projeto utiliza GitHub Actions para automatizar o processo de compilação, execução dos testes e geração do arquivo JAR.



O workflow está localizado em:



`.github/workflows/pipeline.yml`



O artefato gerado é armazenado no GitHub Actions.



## Deploy



A aplicação está publicada na plataforma Railway:



https://cadastrodemaquinas-production.up.railway.app



## Versionamento



O projeto utiliza Git e GitHub para controle de versão, com as branches:



- `main`: branch principal.

- `develop`: branch de desenvolvimento.
- `feature/cadastro-maquinas`: desenvolvimento do cadastro de máquinas.

- `feature/testes`: desenvolvimento dos testes automatizados.



## Observação



Os dados da aplicação são armazenados em memória, portanto não possuem persistência após reinicializações da aplicação.



## Objetivo acadêmico



Projeto desenvolvido como atividade de Backend, DevOps e Computação em Nuvem, com o objetivo de aplicar conceitos de desenvolvimento de API REST, testes automatizados, versionamento de código, integração contínua e deploy em nuvem.



