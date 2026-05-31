# Sistema de Cadastro de Produtos
### FIAP  - Java Development 

---

## 📁 Estrutura do Projeto

```
projeto-java/
├── pom.xml
└── src/
    └── br/
        └── com/
            └── fiap/
                └── nano/
                    └── produtos/
                        ├── App.java                         ← Ponto de entrada (main)
                        ├── model/
                        │   ├── Categoria.java
                        │   └── Produto.java
                        ├── repository/
                        │   ├── CategoriaCollectionRepository.java
                        │   └── ProdutoCollectionRepository.java
                        └── view/
                            ├── Opcao.java
                            ├── OpcaoView.java
                            ├── CategoriaView.java
                            └── ProdutoView.java
```

---

## 🚀 Como Executar

### Opção 1 — Usando Maven (recomendado)

```bash
# Compilar
mvn compile

# Executar
mvn exec:java -Dexec.mainClass="br.com.fiap.nano.produtos.App"

# Gerar JAR executável
mvn package

# Rodar o JAR
java -jar target/sistema-produtos.jar
```

### Opção 2 — Usando javac manualmente

```bash
# Criar pasta de saída
mkdir -p out

# Compilar todos os arquivos
javac -encoding UTF-8 -d out $(find src -name "*.java")

# Executar
java -cp out br.com.fiap.nano.produtos.App
```

### Opção 3 — IDE (IntelliJ IDEA / Eclipse / VSCode)

1. Abra a pasta `projeto-java` como projeto Java/Maven
2. Aguarde a IDE indexar os arquivos
3. Abra `App.java` e clique em **Run**

---

## ✅ Funcionalidades

| Opção | Descrição |
|-------|-----------|
| 1 | Cadastrar Categoria |
| 2 | Cadastrar Produto |
| 3 | Alterar dados do Produto |
| 4 | Consultar Produto por ID |
| 5 | Consultar Produtos por Categoria |
| 6 | Encerrar Sistema |

---

## 📦 Dados Pré-carregados

**Categorias:** Eletrônicos, Celulares, Livros, Games

**Produtos:**
- Kindle — Eletrônicos — R$ 899,99
- Iphone 14 PRO MAX — Celulares — R$ 12.999,99

---

## 📋 Requisitos

- Java 17 ou superior (para uso de `toList()` e switch expressions)
- Maven 3.x (opcional, para build simplificado)
