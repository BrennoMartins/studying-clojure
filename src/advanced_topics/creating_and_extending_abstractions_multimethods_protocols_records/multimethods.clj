(ns advanced-topics.creating-and-extending-abstractions-multimethods-protocols-records.multimethods)

;1. Primeiro, qual problema queremos resolver?
;Imagine nosso sistema de pagamentos.

;Temos três modalidades:
(def pagamentos
  [{:tipo :pix :valor 100}
   {:tipo :cartao :valor 200}
   {:tipo :boleto :valor 300}])
;
;Cada modalidade possui uma forma diferente de processamento.
;Uma solução seria utilizar cond, como vimos na aula anterior.
;Mas o Clojure oferece outra abordagem: Multimethods.
;Com elas, podemos definir diferentes implementações de uma mesma função, selecionadas por uma função de despacho (dispatch function).

;2. Conhecendo defmulti
;Primeiro, declaramos nosso multimétodo:
(defmulti processar-pagamento :tipo)

;O que está acontecendo?
;- defmulti declara um multimétodo.
;- processar-pagamento é o nome da operação.
;- :tipo é a função de despacho.
;Quando chamarmos essa função, o Clojure utilizará o valor de :tipo para decidir qual implementação executar.

;Por exemplo:
;(processar-pagamento {:tipo :pix :valor 100})
;A função de despacho retorna :pix.
;Mas ainda não definimos o que fazer com esse resultado.

;3. Definindo os comportamentos com defmethod
;Agora criamos uma implementação para cada modalidade:

(defmethod processar-pagamento :pix [pagamento]
  (println "Processando pagamento via Pix:"
           (:valor pagamento)))

(defmethod processar-pagamento :cartao [pagamento]
  (println "Processando pagamento via cartão:"
           (:valor pagamento)))

(defmethod processar-pagamento :boleto [pagamento]
  (println "Gerando boleto no valor:"
           (:valor pagamento)))

;Vamos experimentar:
(processar-pagamento {:tipo :pix :valor 100})

;Resultado:
;Processando pagamento via Pix: 100

;Agora:
(processar-pagamento {:tipo :boleto :valor 300})

;Resultado:
;Gerando boleto no valor: 300
;Observe que chamamos sempre a mesma função, mas o comportamento muda conforme o valor de :tipo.


;4. Como funciona internamente?
;processar-pagamento -> Recebe o mapa de pagamento
;
;Função de despacho
;Consulta o valor de :tipo
;:pix
;
;Método Pix
;:cartao

;Método Cartão

;:boleto
;Método Boleto

;5. E se chegar um tipo desconhecido?
;Podemos definir um comportamento padrão com :default.
(defmethod processar-pagamento :default [pagamento]
  (println "Modalidade de pagamento não suportada"))

;Agora, se recebermos:
(processar-pagamento {:tipo :dinheiro :valor 50})
;Resultado:
;Modalidade de pagamento não suportada
;Isso evita que o multimétodo falhe simplesmente porque não encontramos uma implementação específica.

;6. Uma característica poderosa: despacho personalizado
;Até agora utilizamos uma keyword (:tipo) como função de despacho.
;Mas podemos utilizar uma função própria.

;Imagine que queremos classificar pagamentos pelo valor:
(defmulti classificar-pagamento
          (fn [pagamento]
            (if (>= (:valor pagamento) 1000)
              :alto
              :baixo)))

;Agora definimos os comportamentos:
(defmethod classificar-pagamento :alto [pagamento]
  "Pagamento de alto valor")

(defmethod classificar-pagamento :baixo [pagamento]
  "Pagamento de baixo valor")

;Testando:
(classificar-pagamento {:valor 1500})
;;; "Pagamento de alto valor"
;
(classificar-pagamento {:valor 100})
;;; "Pagamento de baixo valor"
;Perceba que o despacho não precisa ser baseado em um tipo de dado. Pode ser qualquer valor retornado pela função de despacho.

;7. O que você precisa guardar?
;Função	/ Responsabilidade
;defmulti	/ Declara o multimétodo e sua função de despacho
;defmethod	/ Define uma implementação para determinado resultado do despacho
;:default	/ Define o comportamento padrão

;A principal ideia: defmulti decide qual implementação executar; defmethod define o que cada implementação faz.
;Esse recurso é útil quando temos uma operação comum, mas diferentes regras de comportamento conforme o contexto.
;Na próxima aula vamos avançar para Protocols, que também permitem polimorfismo, mas funcionam de uma maneira diferente dos multimétodos.