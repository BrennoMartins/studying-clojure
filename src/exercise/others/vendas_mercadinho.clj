(ns exercise.others.vendas-mercadinho)

;Contexto
;Você está desenvolvendo o módulo de vendas de um mercadinho.
;O sistema recebe uma coleção de vendas realizadas durante o expediente. Cada venda possui itens, forma de pagamento e status.
;Seu objetivo é desenvolver funções para analisar as vendas e gerar um fechamento de caixa.

;1. Dados de entrada
;Utilize os seguintes dados:
(def vendas
  [{:id 1
    :status :concluida
    :pagamento :dinheiro
    :itens [{:produto "Arroz" :quantidade 2 :preco-unitario 25.0}
            {:produto "Feijão" :quantidade 1 :preco-unitario 8.0}]}

   {:id 2
    :status :concluida
    :pagamento :pix
    :itens [{:produto "Macarrão" :quantidade 3 :preco-unitario 6.0}
            {:produto "Óleo" :quantidade 2 :preco-unitario 7.5}]}

   {:id 3
    :status :cancelada
    :pagamento :dinheiro
    :itens [{:produto "Açúcar" :quantidade 2 :preco-unitario 4.5}]}

   {:id 4
    :status :concluida
    :pagamento :cartao
    :itens [{:produto "Arroz" :quantidade 1 :preco-unitario 25.0}
            {:produto "Açúcar" :quantidade 2 :preco-unitario 4.5}]}

   {:id 5
    :status :concluida
    :pagamento :dinheiro
    :itens [{:produto "Feijão" :quantidade 2 :preco-unitario 8.0}
            {:produto "Óleo" :quantidade 1 :preco-unitario 7.5}]}])

;2. Funcionalidades
;Implemente as seguintes funções:

;1. Calcular o total de uma venda
;Recebe uma venda e calcula o valor total considerando todos os seus itens.
(defn calcular-total-item-venda
  [{:keys [quantidade preco-unitario]}]
  (* quantidade preco-unitario))

(defn calcular-total-venda
  [venda]
  (->> venda
       :itens
       (map calcular-total-item-venda)
       (reduce + 0)))

;2. Identificar vendas concluídas
;Retorna somente as vendas cujo status seja :concluida.
(defn venda-foi-concluida?
  [venda]
  (= (:status venda) :concluida))

(defn vendas-concluidas
  [vendas]
  (filter venda-foi-concluida? vendas))

(venda-foi-concluida? {:id 1
                       :status :concluidaa
                       :pagamento :dinheiro
                       :itens [{:produto "Arroz" :quantidade 2 :preco-unitario 25.0}
                               {:produto "Feijão" :quantidade 1 :preco-unitario 8.0}]})

(vendas-concluidas vendas)


;3. Calcular o faturamento total
;Soma o valor de todas as vendas concluídas. Vendas canceladas não devem entrar no cálculo.
(defn faturamento-total
  [vendas]
  (->> vendas
       vendas-concluidas
       (map calcular-total-venda)
       (reduce + 0)))

;4. Calcular faturamento por forma de pagamento
;Retorna o total recebido por cada modalidade:
;- Dinheiro
;- PIX
;- Cartão

(defn calcula-faturamento-por-forma-pagamento
  [resultado venda]
  (let [soma (calcular-total-venda venda)]
    (update resultado (:pagamento venda) (fnil + 0)  soma)))

(defn faturamento-por-forma-pagamento
  [vendas]
  (let [resultado {}]
    (reduce calcula-faturamento-por-forma-pagamento
            resultado
            (vendas-concluidas vendas))))

(faturamento-por-forma-pagamento vendas)


;5. Identificar o produto mais vendido
;Considere a quantidade total vendida de cada produto, e não o valor financeiro.
Laboratório de estruturas de dados.(defn agrupar-itens-vendas-concluidas
  [vendas]
  (->> vendas
       vendas-concluidas
       (mapcat :itens)
       (group-by :produto)))

(defn calcular-quantidade-vendas-por-produto
  [itens-vendas]
  (map (fn [[produto itens]]
         {:produto    produto
          :quantidade (->> itens
                           (map :quantidade)
                           (reduce + 0))})
       itens-vendas))

(defn calcular-quantidade-max-produto-vendido
  [produtos]
  (->> produtos
       (map :quantidade)
       (reduce max)))
(defn filtrar-produtos-mais-vendidos
  [produtos]
  (when (not-empty produtos)
    (let [quantidade-max (calcular-quantidade-max-produto-vendido produtos)]
      (filter #(= quantidade-max (:quantidade %)) produtos))))

(defn lista-produto-mais-vendido
  [vendas]
  (->> vendas
       agrupar-itens-vendas-concluidas
       calcular-quantidade-vendas-por-produto
       filtrar-produtos-mais-vendidos))

(lista-produto-mais-vendido vendas)
;6. Calcular a quantidade total de itens vendidos
;Some as quantidades de todos os itens das vendas concluídas.

;7. Gerar o fechamento de caixa
;Crie uma função fechamento-caixa que consolide as informações anteriores.

;3. Resultado esperado
;O resultado final deverá ter uma estrutura semelhante a esta:
;{:total-vendas 4
; :faturamento-total 132.0
; :faturamento-por-pagamento
; {:dinheiro 71.5
;  :pix 33.0
;  :cartao 29.5}
; :produto-mais-vendido
; {:produto "Arroz"
;  :quantidade 3}
; :total-itens-vendidos 12}
;Os valores acima são ilustrativos da estrutura. Calcule os resultados efetivos a partir dos dados fornecidos.

