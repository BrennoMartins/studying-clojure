(ns exercise.laboratorio-estruturas-dados.colecao-de-mapas)

;Nível 1 — Coleções de mapas
;Neste nível, vamos trabalhar com vetores contendo mapas.
;Parece simples, mas quero que você pratique diferentes formas de transformar e consolidar informações.
;Cenário: análise de vendas de um mercadinho
;Considere os seguintes dados:

(def vendas
  [{:id 1
    :vendedor "Ana"
    :valor 150.0
    :status :concluida
    :pagamento :dinheiro}

   {:id 2
    :vendedor "Carlos"
    :valor 230.0
    :status :concluida
    :pagamento :pix}

   {:id 3
    :vendedor "Ana"
    :valor 90.0
    :status :cancelada
    :pagamento :dinheiro}

   {:id 4
    :vendedor "Marcos"
    :valor 310.0
    :status :concluida
    :pagamento :cartao}

   {:id 5
    :vendedor "Carlos"
    :valor 120.0
    :status :concluida
    :pagamento :pix}

   {:id 6
    :vendedor "Ana"
    :valor 200.0
    :status :concluida
    :pagamento :cartao}

   {:id 7
    :vendedor "Marcos"
    :valor 80.0
    :status :cancelada
    :pagamento :pix}])

;Desafios
;1. Transformação com map
;Crie uma função que receba a coleção de vendas e retorne apenas:
;- ID da venda;
;- Nome do vendedor;
;- Valor da venda.
;Resultado esperado:
;[{:id 1 :vendedor "Ana" :valor 150.0}
; {:id 2 :vendedor "Carlos" :valor 230.0}
; ...]

(defn relatorio-venda
  [vendas]
  (map (fn
         [{:keys [id vendedor valor]}]
         {:id id :vendedor vendedor :valor valor})
       vendas))

(map #(select-keys % [:id :vendedor :valor]) vendas)

(relatorio-venda vendas)

;2. Filtragem com filter
;Retorne somente as vendas concluídas cujo valor seja superior a R$ 150.
(filter #(> (:valor %) 150 ) vendas)

;3. Consolidação com reduce
;Calcule o faturamento total considerando somente as vendas concluídas.
(->> vendas
  (filter #(= (:status %) :concluida))
  (map :valor)
  (reduce + 0))


(reduce
  (fn [total {:keys [valor status]}]
    (if (= status :concluida)
      (+ total valor)
      total))
  0
  vendas)

;Aqui quero que você pratique o reduce diretamente, sem usar map antes dele.

;4. Contabilização
;Calcule quantas vendas concluídas cada vendedor realizou.




;Resultado esperado:
;{"Ana" 2
; "Carlos" 2
; "Marcos" 1}
;5. Relatório de faturamento por vendedor
;Agora calcule o faturamento de cada vendedor, considerando somente vendas concluídas.
;
;Resultado esperado:
;[{:vendedor "Ana" :faturamento 350.0}
; {:vendedor "Carlos" :faturamento 350.0}
; {:vendedor "Marcos" :faturamento 310.0}]
;6. Desafio de composição
;Crie uma função que retorne o vendedor com maior faturamento.
;
;Se houver empate, retorne todos os vendedores empatados.
;Como quero que você resolva
;Não vou indicar antecipadamente quais funções usar em cada desafio. Quero que você decida como percorrer os dados.
;
;Uma regra importante: antes de escrever qualquer código, observe a estrutura da coleção e pense no que cada elemento representa.
;
;Para cada desafio, vamos fazer code review focado exclusivamente nos problemas, ajustes e melhorias.
;Vamos começar pelo desafio 1
;Não precisa resolver os seis de uma vez.
;
;Quero que você me envie sua implementação do primeiro desafio. Depois revisamos e avançamos para o segundo.
;
;O objetivo não é velocidade, é desenvolver autonomia para olhar uma estrutura de dados e saber como trabalhar com ela.