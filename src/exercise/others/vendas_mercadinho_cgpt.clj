(ns exercise.others.vendas-mercadinho-cgpt)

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


;; 1. Cálculo do total de uma venda

(defn valor-total-item
  [{:keys [quantidade preco-unitario]}]
  (* quantidade preco-unitario))

(defn total-venda
  [{:keys [itens]}]
  (->> itens
       (map valor-total-item)
       (reduce + 0)))


;; 2. Identificação de vendas concluídas

(defn venda-concluida?
  [{:keys [status]}]
  (= status :concluida))

(defn vendas-concluidas
  [vendas]
  (filter venda-concluida? vendas))


;; 3. Faturamento total

(defn faturamento-total
  [vendas]
  (->> vendas
       vendas-concluidas
       (map total-venda)
       (reduce + 0)))


  ;; 4. Faturamento por forma de pagamento

  (defn faturamento-por-pagamento
    [vendas]
    (->> vendas
         vendas-concluidas
         (group-by :pagamento)
         (map (fn [[pagamento vendas]]
                [pagamento
                 (->> vendas
                      (map total-venda)
                      (reduce + 0))]))
         (into {})))


  ;; 5. Produto mais vendido

  (defn quantidade-por-produto
    [vendas]
    (->> vendas
         vendas-concluidas
         (mapcat :itens)
         (group-by :produto)
         (map (fn [[produto itens]]
                {:produto produto
                 :quantidade (->> itens
                                  (map :quantidade)
                                  (reduce + 0))}))))

  (defn produto-mais-vendido
    [vendas]
    (->> vendas
         quantidade-por-produto
         (sort-by :quantidade >)
         first
         (select-keys [:produto :quantidade])))


  ;; 6. Quantidade total de itens vendidos

  (defn total-itens-vendidos
    [vendas]
    (->> vendas
         vendas-concluidas
         (mapcat :itens)
         (map :quantidade)
         (reduce + 0)))


  ;; 7. Fechamento de caixa

  (defn fechamento-caixa
    [vendas]
    (let [vendas-concluidas (vendas-concluidas vendas)]
      {:total-vendas (count vendas-concluidas)
       :faturamento-total (faturamento-total vendas)
       :faturamento-por-pagamento (faturamento-por-pagamento vendas)
       :produto-mais-vendido (produto-mais-vendido vendas)
       :total-itens-vendidos (total-itens-vendidos vendas)}))


  ;; Execução

  (fechamento-caixa vendas)