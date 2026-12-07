# Documentação Técnica — Sistema Hospitalar

**Curso:** Técnico em Desenvolvimento de Sistemas  
**Unidade Curricular:** Programação de Aplicativos  
**Aluno:** Davi Rafaeli  

---

## 1. Escopo do Sistema
Sistema mínimo para controle básico de **médicos**, **pacientes**, **leitos** e **internações** de uma unidade hospitalar, desenvolvido em **Java (Console)** com persistência em **MySQL (JDBC)** seguindo arquitetura **MVC + DAO**.

### Estrutura do Projeto
- `com.hospitalar.model` — Entidades (`Paciente`, `Medico`, `Leito`, `Internacao`) e DAOs (`PacienteDAO`, `MedicoDAO`, `LeitoDAO`, `InternacaoDAO`)
- `com.hospitalar.controller` — Regras de negócio e validações (`PacienteController`, `MedicoController`, `LeitoController`, `InternacaoController`)
- `com.hospitalar.view` — Menus interativos no console (`PacienteView`, `MedicoView`, `LeitoView`, `InternacaoView`)
- `com.hospitalar.util` — Conexão com o banco (`ConnectionFactory`)
- `com.hospitalar.Main` — Menu principal unificando todas as views
- `infra/cria-projeto_SH.sql` — Script de criação do banco `db_hospital`

---

## 2. Requisitos

### Requisitos Funcionais (RF)
| Código | Nome | Descrição |
|---|---|---|
| **RF01** | Cadastrar Corpos Médicos | Permite registrar médicos impedindo duplicidade no CRM (`RN01`). |
| **RF02** | Alocar Leitos Hospitalares | Verifica disponibilidade do leito e impede internação em leitos ocupados (`RN02`). |
| **RF03** | Registrar Internação | Cria o registro de internação com data de entrada e altera o status do leito para "Ocupado" (`RN03`). |
| **RF04** | Processar Alta Hospitalar | Registra a data de alta e altera o status do leito associado para "Livre" (`RN04`). |
| **RF05** | Validar Intervalo de Internação | Impede que a data de alta seja anterior à data de entrada (`RN05`). |

### Requisitos Não Funcionais (RNF)
| Código | Descrição |
|---|---|
| **RNF01** | Atender às diretrizes da LGPD, protegendo dados sensíveis dos pacientes (CPF mascarado nas listagens no padrão `***.222.333-**`). |
| **RNF02** | Exibir a disponibilidade dos leitos de forma clara (status `Livre` / `Ocupado` e consulta dedicada de leitos disponíveis). |

---

## 3. Regras de Negócio (RN)
- **RN01 (Unicidade de CRM):** O CRM do médico deve ser único em todo o sistema.
- **RN02 (Ocupação Exclusiva de Leito):** Um leito ocupado não pode receber outro paciente até ser liberado.
- **RN03 (Atualização de Status de Leito):** Ao cadastrar uma internação, o leito muda automaticamente para `ocupado = true`.
- **RN04 (Fechamento e Liberação):** Ao registrar a alta médica, o leito associado volta automaticamente para `ocupado = false`.
- **RN05 (Coerência de Datas):** A data de alta não pode ser anterior à data de entrada.

---

## 4. Casos de Uso

### Atores
- **Atendente / Recepcionista:** Cadastra pacientes, médicos, leitos, registra internações e consulta disponibilidade.
- **Médico:** Acompanha internações e registra alta médica.

### Mapeamento
- **UC01 — Cadastrar Médico e Paciente** (`RF01`, `RN01`)
- **UC02 — Consultar Leitos Disponíveis** (`RF02`, `RN02`)
- **UC03 — Registrar Internação** (`RF02`, `RF03`, `RN02`, `RN03`)
- **UC04 — Processar Alta Hospitalar** (`RF04`, `RF05`, `RN04`, `RN05`)

### Fluxo Principal — UC03 (Registrar Internação)
1. O atendente informa o CPF do paciente e o CRM do médico responsável.
2. O sistema lista os leitos com status `Livre` (`RN02`).
3. O atendente informa o número do leito.
4. O sistema valida os dados e cria a internação com a data de entrada atual.
5. O sistema atualiza o status do leito para `Ocupado` (`RN03`).

---

## 5. Modelagem do Banco de Dados (`db_hospital`)

| Tabela | Colunas |
|---|---|
| `medico` | `id_medico (PK)`, `nome`, `crm (UNIQUE)`, `especialidade` |
| `paciente` | `id_paciente (PK)`, `nome`, `cpf (UNIQUE)`, `data_nascimento` |
| `leito` | `id_leito (PK)`, `numero_quarto (UNIQUE)`, `tipo`, `ocupado` |
| `internacao` | `id_internacao (PK)`, `id_paciente (FK)`, `id_medico (FK)`, `id_leito (FK)`, `data_entrada`, `data_alta` |

**Relacionamentos:**
- `Paciente (1) : (N) Internacao`
- `Medico (1) : (N) Internacao`
- `Leito (1) : (N) Internacao`

---

