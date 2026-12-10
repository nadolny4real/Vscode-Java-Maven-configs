# VS Code + Java 21 + Maven + JavaFX + SQLite (configs prontas)

Repositório com um **projeto base** e as **configurações do VS Code** para programar em Java no Linux (focado em Arch Linux), usando:

- **Java 21 (OpenJDK)**
- **Maven**
- **JavaFX** (controls + FXML)
- **SQLite** (JDBC)
- Exemplos com **`BigDecimal`** e **`java.time`**

> O objetivo é você clonar/abrir este repositório e já ter o ambiente de projeto pronto no VS Code.

---

## Estrutura

```text
.
├── pom.xml
├── .gitignore
├── .vscode/
│   ├── extensions.json    # extensões recomendadas
│   ├── settings.json      # configurações Java/Maven do workspace
│   ├── tasks.json         # tarefas Maven/JavaFX
│   └── launch.json        # configuração de execução
└── src/main/java/com/exemplo/app/
    ├── MainApp.java       # app JavaFX (demo BigDecimal + java.time)
    └── Database.java      # demo SQLite com BigDecimal + LocalDateTime
```

---

## 1) Instalar o Java 21 e o Maven

### Arch Linux (pacman)

```bash
sudo pacman -Syu
sudo pacman -S --needed jdk21-openjdk maven
```

Defina o JDK 21 como padrão do sistema:

```bash
sudo archlinux-java status
sudo archlinux-java set java-21-openjdk
```

Verifique:

```bash
java -version
javac -version
mvn -version
```

> O `settings.json` deste workspace aponta para: `/usr/lib/jvm/java-21-openjdk`.  
> Se o seu JDK estiver em outro caminho, ajuste `java.jdt.ls.java.home` e `terminal.integrated.env.linux.JAVA_HOME`.

### Ubuntu/Debian (referência)

```bash
sudo apt update
sudo apt install -y openjdk-21-jdk maven
java -version
mvn -version
```

### Fedora (referência)

```bash
sudo dnf install -y java-21-openjdk-devel maven
java -version
mvn -version
```

---

## 2) Instalar o VS Code

No Arch (pacote oficial `code` nos repositórios):

```bash
sudo pacman -S --needed code
```

Depois abra o projeto:

```bash
code /caminho/para/Vscode-Java-Maven-configs
```

---

## 3) Extensões do VS Code (Java)

Este repo recomenda as extensões pelo `.vscode/extensions.json`. Ao abrir a pasta, o VS Code vai sugerir a instalação.

Pacote principal:
- **Extension Pack for Java** (`vscjava.vscode-java-pack`)

Ele inclui (entre outras):
- Language Support for Java (Red Hat) — `redhat.java`
- Debugger for Java — `vscjava.vscode-java-debug`
- Maven for Java — `vscjava.vscode-maven`
- Test Runner for Java — `vscjava.vscode-java-test`
- Project Manager for Java — `vscjava.vscode-java-dependency`

### Instalação manual (linha de comando)

```bash
code --install-extension vscjava.vscode-java-pack
```

(ou instale individualmente: `redhat.java`, `vscjava.vscode-maven`, `vscjava.vscode-java-debug`, `vscjava.vscode-java-test`, `vscjava.vscode-java-dependency`)

---

## 4) Como rodar o projeto

### Opção A — Terminal (recomendado para JavaFX)

Na raiz do projeto:

```bash
mvn clean javafx:run
```

### Opção B — Tasks do VS Code

`Ctrl+Shift+P` → **Tasks: Run Task**:

- `Maven: compile` — compila o projeto
- `Maven: package` — gera o pacote (sem testes)
- `JavaFX: run` — executa a aplicação JavaFX via Maven

### Opção C — Run/Debug do VS Code

O arquivo `.vscode/launch.json` inclui uma configuração **"Launch MainApp"**.
Para projetos JavaFX, a forma mais confiável é executar via Maven (`mvn javafx:run` / task `JavaFX: run`), pois o plugin configura corretamente o módulo do JavaFX.

---

## 5) O que o exemplo faz

- **`MainApp.java`**
  - Interface JavaFX simples.
  - Soma dois valores usando **`BigDecimal`** (precisão decimal).
  - Mostra a data atual usando **`java.time.LocalDate`**.
  - Botão para testar integração com SQLite.

- **`Database.java`**
  - Cria/conecta no banco `app.db` (SQLite) na raiz do projeto.
  - Cria a tabela `transacoes`.
  - Insere e lê um registro usando:
    - **`BigDecimal`** (armazenado como `TEXT` com `toPlainString()` para preservar precisão)
    - **`java.time.LocalDateTime`** (armazenado em formato ISO)

Ao clicar em **"Testar SQLite"**, o arquivo `app.db` será criado automaticamente.

---

## 6) Configurações do VS Code incluídas (workspace)

Arquivo: `.vscode/settings.json`

- `java.configuration.updateBuildConfiguration`: `automatic`
- `java.jdt.ls.java.home`: `/usr/lib/jvm/java-21-openjdk`
- `JAVA_HOME` no terminal integrado (Linux): `/usr/lib/jvm/java-21-openjdk`
- Organização de imports ao salvar
- Formatador padrão Java: `redhat.java`

Ajuste os caminhos do JDK se a sua distro usar outro diretório.

---

## 7) Comandos úteis

```bash
# compilar
mvn -DskipTests compile

# empacotar
mvn -DskipTests package

# rodar JavaFX
mvn javafx:run

# limpar build
mvn clean
```

---

## 8) Personalização rápida

- Altere o pacote/base do projeto em `pom.xml` (`groupId`, `artifactId`, `main.class`).
- Renomeie o pacote Java `com.exemplo.app` conforme sua necessidade.
- Para adicionar dependências, inclua no `pom.xml`.

---

## Troubleshooting

- **`java`/`javac`/`mvn` não encontrados**: instale os pacotes e confira o `PATH`.
- **VS Code não reconhece o JDK 21**: confira `java.jdt.ls.java.home` em `.vscode/settings.json` e o JDK padrão (`archlinux-java status`).
- **JavaFX não abre pelo botão Run**: use `mvn javafx:run` (task `JavaFX: run`).
- **Erro de dependências Maven**: rode `mvn -U clean package` para forçar atualização.

---

## Licença

Use livremente como base para seus projetos.
