(ns advanced-topics.working-with-jvm.java-interop.importing
    (:import
      [java.util Date ArrayList]
      [java.io File]
      [java.math BigDecimal]))

;1. O problema dos nomes completos
;Imagine que queremos criar uma data usando a classe Date.
;Podemos fazer assim:
(def data (Date.))

;Funciona perfeitamente. Mas imagine que precisamos utilizar várias classes do pacote java.util:
;(def data (Date.))
;(def lista (java.util.ArrayList.))
;(def mapa (java.util.HashMap.))
;Escrever o caminho completo de cada classe pode deixar o código verboso.

;É aqui que entra o import.
;2. Importando classes Java
;No Clojure, podemos utilizar :import dentro da declaração ns.
;(ns meu-projeto.core
;  (:import [java.util Date ArrayList HashMap]))
;Agora podemos utilizar os nomes simples:
(def data (Date.))
(def lista (ArrayList.))
(def mapa (HashMap.))
;Observe que não precisamos mais escrever java.util.

;3. Importando classes de pacotes diferentes
;Também podemos importar classes de pacotes distintos:
;(ns meu-projeto.core
;  (:import
;    [java.util Date ArrayList]
;    [java.io File]
;    [java.math BigDecimal]))
;
;
;Depois:
(def data (Date.))
(def lista (ArrayList.))
(def arquivo (File. "/tmp/teste.txt"))
(def valor (BigDecimal. "100.50"))
;Cada grupo indica o pacote e as classes que queremos importar.

;4. Importando fora da declaração ns
;Também existe a função import:
;(import java.util.Date)

;Depois podemos utilizar:
;(Date.)
;Entretanto, em projetos organizados, normalmente preferimos declarar os imports diretamente no ns.

;5. Comparação com Java
;Em Java:
;import java.util.Date;
;import java.util.ArrayList;
;
;public class Main {
;                   public static void main(String[] args) {
;                                                           Date data = new Date();
;                                                           ArrayList<String> lista = new ArrayList<>();
;                                                           }
;                   }
;
;
;Em Clojure:
;(ns meu-projeto.core
;  (:import [java.util Date ArrayList]))
;
;(def data (Date.))
;(def lista (ArrayList.))

;A finalidade é a mesma: permitir utilizar classes pelo nome simples.

;6. Atenção: import não é require
;Essa diferença é especialmente importante no Clojure:
;Recurso	/ O que carrega
;require	/ Namespaces Clojure
;import	/ Classes Java

;Exemplos:
;;; Namespace Clojure
;(require '[clojure.string :as str])
;
;(str/upper-case "clojure")
;
;;; Classe Java
;(import java.util.Date)
;
;(Date.)
;Não confunda os dois mecanismos: eles resolvem problemas diferentes.

;O que guardar?
;- :import é utilizado dentro de ns.
;- Podemos importar uma ou várias classes Java.
;- Depois da importação, podemos utilizar o nome simples da classe.
;- require carrega namespaces Clojure; import disponibiliza classes Java.