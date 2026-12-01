(ns advanced-topics.creating-and-extending-abstractions-multimethods-protocols-records.protocols)

;1. O que é um Protocol?
;Um Protocol define um conjunto de operações que diferentes tipos de dados podem implementar.
;Pense nele como um contrato.

;Imagine que nosso sistema financeiro trabalha com diferentes formas de pagamento:
;- Pix;
;- Cartão;
;- Boleto.
;Todos precisam oferecer uma operação chamada processar.

;Em Java, provavelmente você criaria uma interface:
;public interface Pagamento {
;                            void processar();
;                            }
;

;Em Clojure, podemos criar um Protocol:
(defprotocol Pagamento
  (processar [this]))

;Aqui declaramos:
;- Pagamento: nome do Protocol.
;- processar: operação exigida.
;- this: representa o objeto que receberá a chamada.
;Importante: o Protocol declara o contrato, mas ainda não implementa o comportamento.

;2. Implementando um Protocol
;Agora vamos criar diferentes tipos que implementam esse contrato.

;Para isso, utilizamos defrecord, que estudaremos mais profundamente na próxima aula.
(defrecord Pix [valor]
  Pagamento
  (processar [this]
    (str "Processando Pix de R$ " valor)))

;Outro tipo:
(defrecord Cartao [valor]
  Pagamento
  (processar [this]
    (str "Processando cartão de R$ " valor)))

;E outro:
(defrecord Boleto [valor]
  Pagamento
  (processar [this]
    (str "Gerando boleto de R$ " valor)))

;Observe que cada tipo implementa o mesmo Protocol, mas possui sua própria implementação.

;3. Utilizando os tipos
;Podemos criar instâncias:
(def pagamento-pix (->Pix 100))
(def pagamento-cartao (->Cartao 200))
(def pagamento-boleto (->Boleto 300))

;E chamar a mesma operação:
(processar pagamento-pix)
;
;Também:
(processar pagamento-cartao)
;; "Processando cartão de R$ 200"

(processar pagamento-boleto)
;; "Gerando boleto de R$ 300"
;A função é a mesma. O comportamento depende do tipo do objeto.

;4. Como isso se compara com Multimethods?
;Essa é a parte mais importante da aula.

;Os dois mecanismos permitem polimorfismo, mas a maneira de escolher o comportamento é diferente.
;Multimethods /	Protocols
;Utilizam uma função de despacho	/ Utilizam o tipo do objeto
;Podem despachar por qualquer valor	/ Despacham pelo tipo
;Podem considerar vários critérios	/ Organizam um conjunto de operações por tipo
;Implementações são definidas com defmethod	/ Implementações são definidas com defrecord, deftype ou extend-protocol

;Uma forma de pensar:
;- Multimethod: qual comportamento devo executar para este contexto?
;- Protocol: quais operações este tipo sabe executar?

;5. Um detalhe importante: podemos implementar Protocols em tipos existentes
;Não precisamos criar um defrecord para cada implementação.

;Por exemplo, podemos estender o Protocol para tipos que já existem:
;(extend-protocol Pagamento
;  String
;  (processar [this]
;    (str "Processando pagamento: " this))
;
;  java.lang.Long
;  (processar [this]
;    (str "Processando pagamento de R$ " this)))
;
;
;Agora podemos fazer:
;(processar "Pix")
;;; "Processando pagamento: Pix"
;
;(processar 150)
;;; "Processando pagamento de R$ 150"

;Isso demonstra uma característica poderosa: podemos adicionar comportamentos a tipos existentes sem precisar modificar sua implementação original.


;6. Quando utilizar Protocols?
;Imagine que você está construindo uma aplicação e possui diferentes tipos de notificações:
;- E-mail;
;- SMS;
;- Push notification.
;Todos precisam oferecer uma operação enviar.

;Um Protocol pode definir esse contrato, permitindo que cada implementação cuide dos detalhes de envio.

;Isso ajuda a manter o restante da aplicação desacoplado dos detalhes de cada implementação.
;O que guardar desta aula?
;1. defprotocol declara um contrato de operações.
;2. Diferentes tipos podem implementar o mesmo Protocol.
;3. Cada tipo fornece sua própria implementação.
;4. extend-protocol permite estender tipos existentes.
;5. Protocols são uma ferramenta de polimorfismo baseada em tipos.