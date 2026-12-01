(ns advanced-topics.working-with-jvm.java-interop.interop-syntax
  (:import (java.util Date)))

;1. O que é Java Interop?
;Interop é a capacidade de duas linguagens trabalharem juntas.
;Como Clojure e Java executam na JVM, podemos utilizar classes Java diretamente no Clojure.
;Por exemplo, imagine que queremos transformar uma String em letras maiúsculas.
;Em Java:
;String nome = "brenno";
;nome.toUpperCase();

;Em Clojure:
(.toUpperCase "brenno")
;Resultado:
;"BRENN0"

;Perceba a diferença: no Clojure, usamos um ponto (.) antes do nome do método.


;2. Chamando métodos de objetos
;A sintaxe geral é:
;(.metodo objeto argumentos)

;Exemplo:
(def nome "Clojure")
(.toUpperCase nome)
;;; "CLOJURE"

(.length nome)
;;; 7
;
(.contains nome "j")
;;; true

;Compare com Java:
;nome.toUpperCase();
;nome.length();
;nome.contains("j");
;A lógica é exatamente a mesma. O que muda é a sintaxe.

;3. Criando objetos Java
;Em Java, usamos new para instanciar uma classe:
;Date data = new Date();

;No Clojure, usamos o nome da classe seguido de ponto:
(def data (Date.))

;Observe o ponto depois de Date.

;Outro exemplo:
(def texto (String. "Olá mundo"))
;É equivalente a:
;String texto = new String("Olá mundo");

;Também podemos utilizar o atalho new:
;(new java.util.Date)
;As duas formas criam uma instância da classe.

;4. Chamando métodos estáticos
;Métodos estáticos pertencem à classe, não a uma instância específica.
;Em Java:
;Math.abs(-10);
;Math.max(10, 20);

;Em Clojure:
(Math/abs -10)
;;; 10
;
(Math/max 10 20)
;;; 20

;A sintaxe é:
;(Classe/metodo argumentos)

;Mais um exemplo:
(System/currentTimeMillis)
;Retorna o horário atual em milissegundos desde 1º de janeiro de 1970 (Unix epoch).

;5. Acessando atributos de objetos
;Também podemos acessar campos de objetos Java.
;
;Imagine uma classe Java com um atributo público:
;public class Produto {
;                      public String nome = "Arroz";
;                      }
;
;
;No Clojure:
;(.-nome produto)
;
;
;O .- indica acesso a um campo, e não chamada de método.
;
;É importante não confundir:
;Clojure	/ Significado
;(.getName objeto)	 / Chama o método getName
;(.-name objeto)	/ Acessa o campo name
;
;Na prática, prefira métodos de acesso quando a classe disponibilizar uma API apropriada, em vez de depender diretamente dos campos.

;6. Resumo das sintaxes
;Este é o quadro mais importante desta aula:
;Operação	Sintaxe / Clojure	Exemplo
;Método de instância	/ (.metodo objeto)	(.length "ABC")
;Construtor	(Classe. args) / 	(String. "ABC")
;Método estático	/ (Classe/metodo args)	(Math/abs -10)
;Campo de objeto	/ (.-campo objeto)	(.-nome produto)

;7. Vamos experimentar no REPL
;Execute estes exemplos:
;(.toUpperCase "clojure")
;
;(.length "programacao")
;
;(Math/pow 2 3)
;
;(Math/abs -150)
;
;(def data (java.util.Date.))
;
;(.toString data)
;
;
;O objetivo é perceber que estamos utilizando classes Java sem precisar escrever código Java separado.
;Uma observação importante: essa interoperabilidade não significa que devemos transformar toda aplicação Clojure em Java disfarçado.
; O ideal é continuar utilizando as estruturas funcionais do Clojure e recorrer ao Java quando precisarmos de funcionalidades do ecossistema JVM.