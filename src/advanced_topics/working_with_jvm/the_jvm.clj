(ns advanced-topics.working-with-jvm.the-jvm)

;1. O que é a JVM?
;JVM significa Java Virtual Machine (Máquina Virtual Java).
;Apesar do nome, ela não executa apenas programas Java.
;Ela consegue executar programas escritos em diferentes linguagens que compilam para bytecode compatível com a JVM.

;Por exemplo:
;- Java
;- Clojure
;- Kotlin
;- Scala
;- Groovy
;A ideia central é que essas linguagens podem gerar um formato intermediário chamado bytecode, que a JVM consegue executar.

;2. Como isso funciona?
;Imagine que você escreveu um programa Java:
;public class Main {
;                   public static void main(String[] args) {
;                                                           System.out.println("Olá!");
;                                                           }
;                   }
;
;O compilador Java transforma esse código em bytecode, normalmente armazenado em um arquivo .class.

;O fluxo fica assim:
;Código-fonte
;Main.java

;Compilador Java
;javac

;Bytecode
;Main.class

;JVM
;Interpreta e compila o bytecode para execução na máquina

;Programa em execução

;A JVM também possui mecanismos como o JIT (Just-In-Time Compiler),
;que compila partes do bytecode para código nativo durante a execução, otimizando o desempenho.

;3. E onde entra o Clojure?
;O Clojure também compila seu código para bytecode da JVM.

;Por exemplo:
;(defn saudacao [nome]
;  (str "Olá, " nome "!"))

;Quando executamos esse código, o Clojure utiliza sua infraestrutura de compilação para gerar classes e bytecode compatíveis com a JVM.
;Isso significa que podemos utilizar recursos do ecossistema Java diretamente no Clojure.

;Por exemplo, uma classe Java:
(System/getProperty "java.version")
;Esse código consulta a versão da JVM utilizando a classe System do Java.
;Perceba a importância disso: você não está limitado às funções e bibliotecas próprias do Clojure. Pode aproveitar praticamente todo o ecossistema Java.

;4. O que precisamos guardar desta primeira parte?
;- A JVM é o ambiente que executa bytecode.
;- Java e Clojure são linguagens diferentes, mas podem executar sobre a mesma JVM.
;- O Clojure compila seu código para bytecode compatível com a JVM.
;- Essa integração permite que Clojure utilize classes e bibliotecas Java.