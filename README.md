# 🖊️ Projeto Canetas - Encapsulamento com Getters e Setters

## 📋 Sobre o Projeto

Este é um projeto **didático e evolutivo** que demonstra o conceito de **Encapsulamento** através de **Getters e Setters** em Java. É uma evolução do projeto anterior, agora implementando as melhores práticas de proteção de dados e controle de acesso aos atributos.

> **Objetivo:** Aprender encapsulamento completo e manipulação segura de atributos através de métodos acessores (getters) e modificadores (setters).

---

## 🎯 Evolução do Projeto

### **Versão Anterior (Sem Encapsulamento)**
```java
public String modelo;  // ❌ Acesso direto
caneta.modelo = "BIC"; // ❌ Sem controle
```

### **Versão Atual (Com Encapsulamento)**
```java
private String modelo;           // ✅ Protegido
caneta.setModelo("BIC");        // ✅ Acesso controlado
String m = caneta.getModelo();  // ✅ Leitura segura
```

---

## 🔐 Conceito de Encapsulamento

**Encapsulamento** é um dos pilares da POO que protege os dados internos de uma classe, permitindo acesso apenas através de métodos controlados.

### **Benefícios:**
1. ✅ **Proteção de dados** - Impede modificações indevidas
2. ✅ **Validação** - Garante que valores sejam válidos
3. ✅ **Flexibilidade** - Altera implementação sem quebrar código externo
4. ✅ **Manutenibilidade** - Facilita mudanças futuras
5. ✅ **Segurança** - Controla quem acessa o quê

---

## 📚 Getters e Setters Explicados

### **Setter (set)**
Método que **define/modifica** o valor de um atributo privado.

```java
public void setModelo(String valor) {
    this.modelo = valor;
}
```

**Características:**
- `public` - Acessível externamente
- `void` - Não retorna nada
- Recebe parâmetro com o novo valor
- Pode incluir validações

### **Getter (get)**
Método que **retorna/lê** o valor de um atributo privado.

```java
public String getModelo() {
    return this.modelo;
}
```

**Características:**
- `public` - Acessível externamente
- Retorna o tipo do atributo
- Não recebe parâmetros
- Apenas lê, não modifica

---

## 📁 Estrutura do Projeto

```
projeto-canetas-encapsulamento/
│
├── Canetas.java      # Classe modelo com encapsulamento completo
├── App.java          # Classe principal executável
├── Canetas.class     # Bytecode compilado
└── App.class         # Bytecode compilado
```

---

## 🔍 Análise Detalhada do Código

### **Canetas.java** - Encapsulamento Completo

```java
public class Canetas {
    
    // ========== ATRIBUTOS PRIVADOS (ENCAPSULADOS) ==========
    // Todos os atributos agora são PRIVATE
    // Não podem ser acessados diretamente de fora da classe
    
    private String modelo;      // Modelo da caneta
    private String cor;         // Cor da tinta
    private float ponta;        // Espessura da ponta
    private int carga;          // Nível de carga
    private boolean tampada = true; // Estado da tampa
    
    
    // ========== MÉTODOS SETTERS (MODIFICADORES) ==========
    // Permitem ALTERAR os valores dos atributos privados
    
    /**
     * Define o modelo da caneta
     * @param valor - novo modelo
     */
    public void setModelo(String valor) {
        this.modelo = valor;
    }
    
    /**
     * Define a cor da caneta
     * @param valor - nova cor
     */
    public void setCor(String valor) {
        this.cor = valor;
    }
    
    /**
     * Define a espessura da ponta
     * @param valor - nova espessura
     */
    public void setPonta(float valor) {
        this.ponta = valor;
    }
    
    /**
     * Define o nível de carga
     * @param valor - novo nível
     */
    public void setCarga(int valor) {
        this.carga = valor;
    }
    
    
    // ========== MÉTODOS GETTERS (ACESSORES) ==========
    // Permitem LER os valores dos atributos privados
    
    /**
     * Retorna o modelo da caneta
     * @return modelo atual
     */
    public String getModelo() {
        return this.modelo;
    }
    
    /**
     * Retorna a cor da caneta
     * @return cor atual
     */
    public String getCor() {
        return this.cor;
    }
    
    /**
     * Retorna a espessura da ponta
     * @return ponta atual
     */
    public float getPonta() {
        return this.ponta;
    }
    
    /**
     * Retorna o nível de carga
     * @return carga atual
     */
    public int getCarga() {
        return this.carga;
    }
    
    /**
     * Retorna o estado da tampa
     * @return true se tampada, false se destampada
     */
    public boolean getTampada() {
        return this.tampada;
    }
    
    
    // ========== MÉTODOS DE COMPORTAMENTO ==========
    
    /**
     * Coloca a tampa na caneta
     */
    public void tampar() {
        this.tampada = true;
    }
    
    /**
     * Remove a tampa da caneta
     */
    public void destampar() {
        this.tampada = false;
    }
    
    /**
     * Tenta rabiscar com a caneta
     * Valida se está destampada
     */
    public void rabiscar() {
        if(this.tampada) {
            System.out.println("Não se pode Rabiscar com a Caneta Tampada !!!");
        } else {
            System.out.println("Rabiscando...");
        }
    }
    
    /**
     * Exibe o estado completo da caneta
     */
    public void status() {
        System.out.println("O Modelo: " + this.modelo);
        System.out.println("A Cor: " + this.cor);
        System.out.println("A Ponta: " + this.ponta);
        System.out.println("A Carga: " + this.carga);
        
        if(this.tampada) {
            System.out.println("A Caneta está Tampada.");
        } else {
            System.out.println("A Caneta está Destampada.");
        }
    }
}
```

### **App.java** - Uso dos Getters e Setters

```java
public class App {
    public static void main(String[] args) throws Exception {
        
        // ========== INSTANCIAÇÃO ==========
        Canetas caneta_1 = new Canetas();
        
        
        // ========== USO DOS SETTERS ==========
        // Não podemos mais fazer: caneta_1.modelo = "BIC"
        // Devemos usar os métodos SET
        
        caneta_1.setModelo("Cristal Bic");  // Define o modelo
        caneta_1.setCor("Azul");            // Define a cor
        caneta_1.setCarga(1);               // Define a carga
        caneta_1.setPonta(0.5f);            // Define a ponta
        
        
        // ========== EXECUÇÃO DOS MÉTODOS ==========
        
        // 1. Destampa a caneta
        caneta_1.destampar();
        
        // 2. Exibe o status (destampada)
        caneta_1.status();
        
        // 3. Rabisca (agora pode, pois está destampada)
        caneta_1.rabiscar();
        
        // 4. Exibe status novamente
        caneta_1.status();
        
        // 5. Tampa a caneta
        caneta_1.tampar();
        
        // 6. Exibe status final (tampada)
        caneta_1.status();
        
        
        // ========== EXEMPLO DE USO DOS GETTERS ==========
        // Se precisássemos ler os valores:
        // String modeloAtual = caneta_1.getModelo();
        // String corAtual = caneta_1.getCor();
        // boolean estaTampada = caneta_1.getTampada();
    }
}
```

---

## 📊 Comparação: Antes vs Depois

### **❌ SEM Encapsulamento (Versão Anterior)**

```java
// Classe
public String modelo;

// Uso
caneta.modelo = "BIC";           // Acesso direto
caneta.modelo = "";              // ❌ Aceita valor inválido
caneta.modelo = null;            // ❌ Aceita null
System.out.println(caneta.modelo); // Leitura direta
```

**Problemas:**
- Sem controle sobre valores atribuídos
- Sem validação
- Qualquer código pode alterar
- Difícil de rastrear mudanças

### **✅ COM Encapsulamento (Versão Atual)**

```java
// Classe
private String modelo;

public void setModelo(String valor) {
    // Pode adicionar validação aqui
    this.modelo = valor;
}

public String getModelo() {
    return this.modelo;
}

// Uso
caneta.setModelo("BIC");              // Acesso controlado
// caneta.modelo = ""; ❌ ERRO DE COMPILAÇÃO
String m = caneta.getModelo();        // Leitura controlada
```

**Benefícios:**
- Controle total sobre valores
- Pode adicionar validações
- Apenas métodos públicos alteram
- Fácil rastrear mudanças

---

## 🎓 Boas Práticas Implementadas

### ✅ **1. Todos Atributos Privados**
```java
private String modelo;  // ✓ Encapsulado
private String cor;     // ✓ Encapsulado
private float ponta;    // ✓ Encapsulado
```

### ✅ **2. Nomenclatura Padrão**
- Setters: `set` + NomeAtributo (PascalCase)
- Getters: `get` + NomeAtributo (PascalCase)
- Para boolean: `is` + NomeAtributo (opcional)

```java
setModelo()  // ✓ Correto
getModelo()  // ✓ Correto
getTampada() // ✓ Correto (ou isTampada())
```

### ✅ **3. Métodos Públicos**
```java
public void setModelo() // ✓ Acessível externamente
public String getModelo() // ✓ Acessível externamente
```

### ✅ **4. Uso de This**
```java
this.modelo = valor; // ✓ Diferencia atributo de parâmetro
```

### ✅ **5. Tipo de Retorno Correto**
```java
public String getModelo() // ✓ Retorna String
public float getPonta()   // ✓ Retorna float
public boolean getTampada() // ✓ Retorna boolean
```

---

## 🔧 Melhorias Avançadas (Próximo Nível)

### **1. Adicionar Validações nos Setters**

```java
public void setModelo(String valor) {
    if (valor == null || valor.trim().isEmpty()) {
        System.out.println("Erro: Modelo não pode ser vazio!");
        return;
    }
    this.modelo = valor;
}

public void setCarga(int valor) {
    if (valor < 0 || valor > 100) {
        System.out.println("Erro: Carga deve estar entre 0 e 100!");
        return;
    }
    this.carga = valor;
}

public void setPonta(float valor) {
    if (valor <= 0) {
        System.out.println("Erro: Ponta deve ser maior que zero!");
        return;
    }
    this.ponta = valor;
}
```

### **2. Criar Construtor Parametrizado**

```java
public Canetas(String modelo, String cor, float ponta, int carga) {
    this.setModelo(modelo);  // Usa setter para validar
    this.setCor(cor);
    this.setPonta(ponta);
    this.setCarga(carga);
    this.tampada = true;
}

// Uso:
Canetas c = new Canetas("BIC", "Azul", 0.5f, 100);
```

### **3. Formatação do Código**

```java
// Em vez de tudo em uma linha:
public void status(){System.out.println("O Modelo: "+ this.modelo +"");}

// Use formatação adequada:
public void status() {
    System.out.println("O Modelo: " + this.modelo);
    System.out.println("A Cor: " + this.cor);
    System.out.println("A Ponta: " + this.ponta + "mm");
    System.out.println("A Carga: " + this.carga + "%");
    
    if(this.tampada) {
        System.out.println("A Caneta está Tampada.");
    } else {
        System.out.println("A Caneta está Destampada.");
    }
}
```

### **4. Implementar toString()**

```java
@Override
public String toString() {
    return String.format(
        "Caneta[modelo=%s, cor=%s, ponta=%.1fmm, carga=%d%%, tampada=%s]",
        modelo, cor, ponta, carga, tampada ? "Sim" : "Não"
    );
}

// Uso:
System.out.println(caneta_1); // Exibe automaticamente
```

### **5. Adicionar Métodos Utilitários**

```java
public boolean podeEscrever() {
    return !this.tampada && this.carga > 0;
}

public void recarregar() {
    this.carga = 100;
    System.out.println("Caneta recarregada!");
}

public boolean estaVazia() {
    return this.carga == 0;
}
```

---

## 📊 Saída do Programa

```
O Modelo: Cristal Bic
A Cor: Azul
A Ponta: 0.5
A Carga: 1
A Caneta está Destampada.
Rabiscando...
O Modelo: Cristal Bic
A Cor: Azul
A Ponta: 0.5
A Carga: 1
A Caneta está Destampada.
O Modelo: Cristal Bic
A Cor: Azul
A Ponta: 0.5
A Carga: 1
A Caneta está Tampada.
```

---

## 🚀 Como Executar

### **1. Compilar**
```bash
javac Canetas.java App.java
```

### **2. Executar**
```bash
java App
```

---

## 💡 Diagrama de Encapsulamento

```
┌─────────────────────────────────────────┐
│           Classe Canetas                │
├─────────────────────────────────────────┤
│  ATRIBUTOS PRIVADOS (-)                 │
│  - modelo: String                       │
│  - cor: String                          │
│  - ponta: float                         │
│  - carga: int                           │
│  - tampada: boolean                     │
├─────────────────────────────────────────┤
│  MÉTODOS PÚBLICOS (+)                   │
│  + setModelo(String): void              │
│  + setCor(String): void                 │
│  + setPonta(float): void                │
│  + setCarga(int): void                  │
│  + getModelo(): String                  │
│  + getCor(): String                     │
│  + getPonta(): float                    │
│  + getCarga(): int                      │
│  + getTampada(): boolean                │
│  + tampar(): void                       │
│  + destampar(): void                    │
│  + rabiscar(): void                     │
│  + status(): void                       │
└─────────────────────────────────────────┘
         ▲
         │ usa
         │
    ┌────┴────┐
    │   App   │
    └─────────┘
```

---

## 📚 Conceitos para Estudar Após Este Projeto

1. **Validação Avançada** - Expressões regulares, limites numéricos
2. **Exceções** - Lançar exceptions em validações
3. **Imutabilidade** - Atributos `final` após construção
4. **Builder Pattern** - Construir objetos complexos
5. **JavaBeans** - Convenções de getters/setters
6. **Record Classes** - Classe imutável automática (Java 14+)
7. **Lombok** - Gerar getters/setters automaticamente
8. **Fluent API** - Encadear setters (`caneta.setModelo().setCor()`)

---

## 🎯 Princípios de Encapsulamento

### **Lei de Demeter (Princípio do Menor Conhecimento)**
```java
// ❌ Ruim - expõe estrutura interna
caneta.getTinta().getCorante().setIntensidade(10);

// ✓ Bom - interface simplificada
caneta.ajustarIntensidadeCor(10);
```

### **Tell, Don't Ask**
```java
// ❌ Ruim - pergunta e decide fora
if(caneta.getTampada()) {
    caneta.destampar();
    caneta.escrever();
}

// ✓ Bom - diz o que fazer, a classe decide
caneta.escrever(); // Método destampa se necessário
```

---

## 🔍 Checklist de Encapsulamento

- [x] Todos atributos são `private`
- [x] Métodos públicos para acesso (getters/setters)
- [x] Nomenclatura padrão (get/set + Nome)
- [x] Validações nos setters
- [ ] Construtor inicializa valores válidos
- [ ] Documentação JavaDoc nos métodos
- [ ] Testes unitários para validações
- [ ] Imutabilidade onde apropriado

---

## 📖 Diferenças Entre as Versões

| Aspecto | Versão Anterior | Versão Atual |
|---------|----------------|--------------|
| Atributos | `public` | `private` ✓ |
| Acesso | Direto | Via métodos ✓ |
| Validação | Não | Possível ✓ |
| Encapsulamento | Parcial | Completo ✓ |
| Controle | Baixo | Alto ✓ |
| Manutenibilidade | Difícil | Fácil ✓ |

---

## 🤝 Contribuindo

Este é um projeto educacional progressivo. Sugestões para melhorar o ensino de encapsulamento são bem-vindas!

---

## 📝 Licença

Projeto livre para fins educacionais.

---

## 👨‍💻 Autor

**Anderson Pires da Cruz**

Desenvolvedor Java focado em aprendizado de POO e boas práticas.

---

## 🎯 Conclusão

Este projeto demonstra a **evolução natural** no aprendizado de POO:

1. ✅ **Primeira versão** - Atributos públicos (funcional, mas inseguro)
2. ✅ **Segunda versão** - Encapsulamento completo com getters/setters
3. 🔜 **Próxima versão** - Validações, construtores, métodos avançados

**Encapsulamento** não é apenas sobre `private` e métodos - é sobre **controle, segurança e design**. Você agora tem uma base sólida para projetos mais complexos! 🚀

---

### 📌 Citações Importantes

> "Encapsulamento não é esconder dados, é controlar o acesso a eles."
> — Princípio de Orientação a Objetos

> "Proteja seus dados como se fossem senhas bancárias."
> — Boas Práticas de Programação

---

### 📖 Referências Recomendadas

- **Livro:** "Clean Code" - Robert C. Martin (Capítulo sobre Encapsulamento)
- **Livro:** "Effective Java" - Joshua Bloch (Item 16: Minimize acessibilidade)
- **Artigo:** Oracle Java Tutorials - Encapsulation
- **Vídeo:** Curso em Vídeo - POO em Java (Aula sobre Encapsulamento)

---

**#Java #POO #Encapsulamento #GettersSetters #CódigoLimpo #BóasPráticas**