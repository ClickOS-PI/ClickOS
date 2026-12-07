<div align="center">

# ClickOS

**Sistema desktop de ordens de serviço digitais para assistências técnicas**

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/UI-Java%20Swing-007396?style=for-the-badge)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-19-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Status](https://img.shields.io/badge/Status-MVP1%20Conclu%C3%ADdo-2EA44F?style=for-the-badge)

*Projeto Integrador — Análise e Desenvolvimento de Sistemas (ADS) · Faculdade SENAI FATESG*  
*Fábrica de Software FS01 · Goiânia, dezembro de 2026*

</div>

---

## Sobre o Projeto

Assistências técnicas de celulares e computadores que ainda utilizam blocos de papel enfrentam lentidão no atendimento e conflitos na entrega de aparelhos. No levantamento da equipe, **100%** relataram falta de controle e lentidão no papel, a busca por históricos antigos leva de **5 a 10 minutos** e **80%** apontaram risco de conflito por avarias ou acessórios sem registro na entrada.

O **ClickOS** foi projetado para rodar **100% off-line** no balcão, entregando agilidade, segurança e rastreabilidade sem excesso de módulos:

- **Abertura rápida de OS** com checklists separados para **avarias na entrada** e **itens recebidos**
- **Aceite obrigatório do Termo de Risco** antes de salvar a ordem de serviço
- **Catálogos de peças, serviços e técnicos** com **congelamento de preços na OS** e cálculo automático do valor estimado
- **Comprovante local em PDF** gerado via **OpenPDF**, sem depender de internet
- **Autenticação local de funcionários**, com troca de senha e recuperação via CPF

---

## Resultados da Validação Prática

No teste presencial com técnico titular, auxiliar de balcão e cliente final:

| Indicador | Resultado obtido | Referência / Meta |
| :--- | :---: | :--- |
| Conclusão das tarefas | **100%** | Todas as tarefas concluídas |
| Tempo médio de abertura da OS | **1 min 35 s** | Meta: menos de 2 minutos |
| Busca de histórico do cliente | **< 3 s** | Resposta rápida no balcão |
| Satisfação e segurança no comprovante | **5 / 5** | Clareza e registro formal |

---

## Arquitetura e Tecnologias

O sistema segue a arquitetura **MVC + DAO** em **4 camadas** sobre o banco relacional **PostgreSQL 19**:

- **View:** `37 telas em Java Swing` (interação no balcão)
- **Controller:** `7 controllers + Validador` (validações e cálculos)
- **Model:** `11 classes` (`PessoaFisica` e `PessoaJuridica` herdando de `Cliente`)
- **Persistence:** `7 DAOs + interfaces` (isolamento do acesso ao PostgreSQL 19)
- **Geração de PDF:** `OpenPDF` para exportação local dos comprovantes

### Tabelas do Banco de Dados (`9 tabelas`)

- **Cadastros:** `Funcionario`, `Cliente`, `Equipamento`, `Tecnico`
- **Operação:** `OrdemServico`
- **Catálogos e vínculos:** `Pecas`, `Servicos`, `PecasOS`, `ServicoOS`

---

## Como Executar Localmente

1. **Ambiente:** instale o **JDK 17+** *(desenvolvido em Java 25)*, o **Apache NetBeans** e o **PostgreSQL 14+** *(desenvolvido no PostgreSQL 19)*.
2. **Banco de dados:**
   - No **pgAdmin 4**, defina a senha do usuário `postgres` como `ClickOS` *(ou ajuste em `src/BancoDeDados/ConexaoBD.java`)*.
   - Crie o banco `clickos` e execute o script `banco/clickos.sql`.
3. **Dependências:** confira os arquivos `.jar` na pasta `requisitos/` (*PostgreSQL JDBC Driver*, *OpenPDF* e *JCalendar*) vinculados ao projeto.
4. **Execução:** abra o projeto no NetBeans, rode **Clean and Build** e execute a partir de `View/telaLogin.java`.

### Acesso de Teste
- **Usuário:** `admin`
- **Senha:** `123456`

---

## Estrutura do Repositório

```text
ClickOS/
├── banco/                            # Banco de Dados PI - ClickOS.pdf e script clickos.sql
├── docs/
│   ├── evidencias/                   # Prints de telas, testes e registros de campo
│   ├── ClickOS_Prototipo_E7_v1.0.pdf # Protótipo navegável da solução
│   ├── ClickOS_Relatorio_IHM_UX.pdf  # Relatório técnico de IHM, UX, auditoria e acessibilidade
│   ├── ERS_ClickOS.pdf               # Especificação de Requisitos de Software (IEEE 830)
│   ├── PS2_FS01_A01... e A02...      # Termo de abertura e ata de entrevista
│   ├── PS2_FS01_E1... a E8...        # Entregas oficiais do INTEGRA (E1 a E8 - v1.0)
│   └── Pitch_ClickOS.pdf             # Apresentação final do Pitch
├── nbproject/                        # Configurações do projeto Apache NetBeans
├── requisitos/                       # Bibliotecas externas (.jar)
└── src/                              # Código-fonte Java (MVC + DAO)
```

---

## Equipe — Fábrica de Software FS01

- Gabriela Clemonez — Banco de Dados e Engenharia de Requisitos
- Guilherme Oliveira — Programação Orientada a Objetos
- Luiz Guilherme — Programação Orientada a Objetos, Validação e Mercado
- Jardeson Vieira — Interface Gráfica
- Gabriel Marciano
