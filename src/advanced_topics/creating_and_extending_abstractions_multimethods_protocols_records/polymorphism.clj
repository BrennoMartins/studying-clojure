(ns advanced-topics.creating-and-extending-abstractions-multimethods-protocols-records.polymorphism)
;
;1. O que é polimorfismo?
;A palavra polimorfismo significa, literalmente, "muitas formas".
;Na programação, significa que podemos utilizar uma mesma operação com diferentes tipos de dados,
; permitindo que cada tipo tenha um comportamento próprio.

;Imagine uma função chamada:
;(processar-pagamento pagamento)
;Ela pode receber um pagamento Pix ou cartão, e cada um pode ser processado de maneira diferente.
;O importante é que quem utiliza a função não precisa conhecer todos os detalhes internos de cada modalidade.

;2. Por que isso é interessante?
;Sem polimorfismo, poderíamos acabar escrevendo algo assim:
;(defn processar-pagamento [pagamento]
;  (cond
;    (= (:tipo pagamento) :pix)
;    (println "Processando Pix")
;
;    (= (:tipo pagamento) :cartao)
;    (println "Processando cartão")
;
;    (= (:tipo pagamento) :boleto)
;    (println "Processando boleto")))

;Funciona, mas imagine quando tivermos 15 modalidades de pagamento.
;A função começa a acumular muitas condições e fica difícil de manter.

;O polimorfismo permite organizar esse comportamento de maneira mais extensível.
;Uma ideia para guardar:
; polimorfismo permite que uma mesma operação tenha diferentes implementações, dependendo do tipo ou de outras características do dado recebido.
