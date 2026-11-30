(ns advanced-topics.working-with-jvm.java-interop.creating-and-mutating-objects)

;1. Relembrando: criando objetos Java
;Como vimos na aula anterior, podemos instanciar objetos Java diretamente no Clojure.
;Por exemplo:
(def data (java.util.Date.))

;Isso cria um objeto da classe java.util.Date.
;Também podemos criar objetos passando argumentos para o construtor:
(def texto (String. "Olá mundo"))
;Até aqui, nenhuma novidade. Agora vamos entender como modificar objetos.

;2. Mutabilidade: uma diferença importante
;Em Clojure, normalmente trabalhamos com estruturas de dados imutáveis.
;Por exemplo:
(def pessoa {:nome "João" :idade 30})
(assoc pessoa :idade 31)
;O assoc não modifica o mapa original. Ele retorna um novo mapa.
;pessoa
;;; {:nome "João" :idade 30}
;Já em Java, existem objetos mutáveis, cujo estado pode ser alterado depois de sua criação.

;Um exemplo é StringBuilder.
;Em Java:
;StringBuilder texto = new StringBuilder("Olá");
;texto.append(" mundo");

;O próprio objeto é modificado.

;No Clojure:
;(def texto (StringBuilder. "Olá"))
;(.append texto " mundo")
;(println texto)
;;; Olá mundo

;Observe que append modifica o objeto existente, em vez de criar um novo StringBuilder.

;3. Alterando propriedades de objetos Java
;Imagine uma classe Java com um campo público:
;public class Produto {
;                      public String nome;
;
;                      public Produto(String nome) {
;                                                   this.nome = nome;
;                                                   }
;                      }
;

;Podemos criar uma instância e alterar o campo pelo Clojure:
;(def produto (Produto. "Arroz"))
;
;(set! (.-nome produto) "Feijão")
;Agora:
;(.-nome produto)
;;; "Feijão"
;

;Aqui aparecem duas sintaxes importantes:
;- (.-nome produto) acessa o campo.
;- set! atribui um novo valor ao campo.
;Esse exemplo pressupõe que a classe Java e seu campo estejam acessíveis no projeto.

;4. Comparando os dois mundos
;Operação	Clojure	Java
;Criar objeto	(StringBuilder. "Olá")	new StringBuilder("Olá")
;Chamar método	(.append texto " mundo")	texto.append(" mundo")
;Alterar campo	(set! (.-nome produto) "Feijão")	produto.nome = "Feijão"

;A diferença conceitual é importante:
;- Nas estruturas imutáveis do Clojure, as transformações produzem novos valores.
;- Nos objetos mutáveis Java, operações podem alterar o estado da mesma instância.

;5. Quando isso é útil?
;Imagine que você está integrando uma biblioteca Java que recebe um StringBuilder, manipula um objeto ou trabalha com alguma API que exige um tipo específico.

;Você não precisa abandonar Clojure para isso. Pode criar e manipular esses objetos diretamente.
;Entretanto, é recomendável manter a mutabilidade concentrada nas fronteiras da aplicação, evitando espalhar efeitos colaterais pelo código funcional.

;O que guardar desta aula?
;1. Clojure consegue criar objetos Java usando construtores.
;2. Métodos Java podem modificar o estado de um objeto.
;3. set! permite alterar campos mutáveis acessíveis.
;4. Nem todo objeto Java é mutável: por exemplo, String é imutável, enquanto StringBuilder é mutável.
;5. Mutabilidade Java e imutabilidade Clojure podem coexistir na mesma aplicação.