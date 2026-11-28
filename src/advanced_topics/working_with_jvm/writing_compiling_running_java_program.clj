(ns advanced-topics.working-with-jvm.writing-compiling-running-java-program
  (:import (java.util Date)))

;1. Object-Oriented Programming in the World's Tiniest Nutshell
;Antes de escrever nosso primeiro programa, precisamos relembrar alguns conceitos de orientação a objetos.
;Em Java, praticamente tudo gira em torno de classes e objetos.
;Classe: é uma definição que descreve atributos e comportamentos.
;Objeto: é uma instância criada a partir de uma classe.

;Imagine uma classe Produto:
;public class Produto {
;                      String nome;
;                      double preco;
;
;                      public Produto(String nome, double preco) {
;                                                                 this.nome = nome;
;                                                                 this.preco = preco;
;                                                                 }
;
;                      public double calcularPreco() {
;                                                     return preco;
;                                                     }
;                      }
;

;Podemos criar objetos a partir dela:
;Produto arroz = new Produto("Arroz", 25.0);
;Produto feijao = new Produto("Feijão", 8.0);

;Temos dois objetos diferentes, criados a partir da mesma classe.
;Classe: Produto
;Atributos
;- nome
;- preco
;Comportamento
;
;- calcularPreco()
;
;Objeto 1
;Arroz
;R$ 25,00

;Objeto 2
;Feijão
;R$ 8,00

;E como isso se relaciona com Clojure?
;Clojure é uma linguagem funcional, mas isso não significa que não possa trabalhar com objetos.
;Podemos criar um objeto Java e chamar seus métodos diretamente.

;Por exemplo:
(def data (Date.))
(.toString data)

;Aqui:
;- java.util.Date. cria uma instância da classe Java Date.
;- data guarda a referência ao objeto.
;- (.toString data) chama o método toString desse objeto.
;Vamos aprofundar essa sintaxe quando chegarmos à seção Java Interop.

;2. Ahoy, World!
;Agora vamos entender o famoso primeiro programa Java: o equivalente ao nosso Hello, World!.
;public class AhoyWorld {
;
;                        public static void main(String[] args) {
;                                                                System.out.println("Ahoy, World!");
;                                                                }
;
;                        }
;
;
;Vamos entender cada parte:
;Código	/ Significado
;public	/ Define visibilidade pública
;class	/ Declara uma classe
;AhoyWorld	/ Nome da classe
;main	/ Método de entrada do programa
;String[] args	/ Argumentos recebidos pela execução
;System.out.println	/ Imprime uma mensagem no terminal

;O método main é o ponto de entrada convencional para iniciar uma aplicação Java.

;3. Compilando e executando

;Suponha que salvamos o código em:
;AhoyWorld.java

;No terminal, executamos:
;javac AhoyWorld.java

;Isso gera:
;AhoyWorld.class

;Depois executamos:
;java AhoyWorld

;Resultado:
;Ahoy, World!

;Observe a diferença:
;- javac: compila o código-fonte.
;- java: executa o programa compilado na JVM.


;4. Packages e Imports
;Agora imagine que temos muitos arquivos Java.
;Precisamos organizar nossas classes para evitar conflitos de nomes e facilitar a manutenção.
;Para isso, utilizamos package.

;Exemplo:
;package com.mercadinho.produtos;
;public class Produto {
;                      // ...
;                      }

;Esse código pertence ao pacote:
;com.mercadinho.produtos

;Para utilizar essa classe em outro arquivo, podemos importar:
;import com.mercadinho.produtos.Produto;
;O import permite referenciar a classe pelo nome simples, em vez de escrever seu nome totalmente qualificado.

;No Clojure, veremos uma ideia semelhante com import e require,
;mas eles não são a mesma coisa: require carrega namespaces Clojure, enquanto import disponibiliza classes Java para uso pelo nome simples.

;5. JAR Files
;JAR significa Java ARchive.

;É um arquivo compactado que pode agrupar:
;- Classes compiladas (.class);
;- Recursos;
;- Metadados;
;- Bibliotecas.

;Imagine que seu sistema tenha dezenas de classes. Em vez de distribuir cada arquivo separadamente, você pode empacotá-las em um único JAR.
;Aplicação Java
;Main.class
;Produto.class
;Venda.class
;resources/
;mercadinho.jar
;Classes e recursos empacotados

;Um JAR executável pode ser iniciado assim:
;java -jar mercadinho.jar
;Isso depende de o JAR estar configurado com uma classe de entrada no manifesto.

;6. O que você precisa guardar
;Conceito	/ Ideia principal
;Classe	/ Define estrutura e comportamento
;Objeto	/ Instância de uma classe
;Método main	/ Ponto de entrada convencional
;javac	/ Compila código Java
;.class	/ Arquivo com bytecode
;package	/ Organiza classes
;import	/ Permite referenciar classes
;JAR	/ Empacota classes e recursos

;Uma observação sobre o material: o print mostra ainda dois subtópicos depois de JAR Files: clojure.jar e Clojure App JARs.
; Vamos estudá-los separadamente, porque são especialmente relevantes para entender como uma aplicação Clojure é executada na JVM.


;1. Comparação entre Java e Clojure
;Etapa	/ Java	/ Clojure
;Código-fonte	/ .java	/ .clj
;Compilador	/ javac	/ Compilador Clojure
;Resultado	/ .class	/ Classes JVM (.class)
;Gerenciamento do projeto	Maven ou Gradle	/ Leiningen ou Clojure CLI
;Execução	JVM	/ JVM

;2. Então, qual é a responsabilidade do Leiningen?
;O Leiningen é uma ferramenta de automação e gerenciamento de projetos Clojure.
;
;Ele pode:
;- Baixar dependências.
;- Organizar o classpath.
;- Executar testes.
;- Iniciar aplicações.
;- Invocar a compilação AOT (Ahead-of-Time).
;- Empacotar aplicações em JARs.
;Mas ele não implementa o compilador Clojure. Ele utiliza a infraestrutura de compilação disponibilizada pelo Clojure.

;Arquivo .clj (Seu código Clojure)
;Leiningen (Prepara o projeto, dependências e classpath)
;Compilador Clojure (Gera bytecode compatível com a JVM)
;JVM (Executa o programa)