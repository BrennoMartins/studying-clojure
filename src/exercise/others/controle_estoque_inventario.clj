(ns exercise.others.controle-estoque-inventario)

;Você está desenvolvendo o módulo de controle de estoque de um mercadinho.
;O sistema recebe uma coleção de produtos e precisa identificar inconsistências, calcular valores e gerar informações para reposição.
;Considere os seguintes dados:
(def produtos
  [{:id 1 :nome "Arroz" :quantidade 10 :estoque-minimo 5 :preco 25.0}
   {:id 2 :nome "Feijão" :quantidade 3 :estoque-minimo 5 :preco 8.0}
   {:id 3 :nome "Macarrão" :quantidade 0 :estoque-minimo 4 :preco 6.0}
   {:id 4 :nome "Óleo" :quantidade 8 :estoque-minimo 3 :preco 7.5}
   {:id 5 :nome "Açúcar" :quantidade 2 :estoque-minimo 6 :preco 4.5}])

;Implemente as seguintes funcionalidades:
;1. Identificar produtos com estoque abaixo do mínimo.
;2. Identificar produtos sem estoque.
;3. Calcular o valor total do estoque.
;4. Calcular quantos produtos diferentes estão cadastrados.
;5. Gerar uma lista de produtos que precisam de reposição, incluindo a quantidade necessária para atingir o estoque mínimo.
;6. Gerar um resumo geral do inventário.
;O resultado final deve ser um mapa contendo as informações do inventário.

(defn produto->saida-relatorio
  [produtos]
  (mapv #(select-keys % [:id :nome]) produtos))

(defn estoque-abaixo-minimo?
  [{:keys [estoque-minimo quantidade]}]
  (> estoque-minimo quantidade))

(defn sem-estoque?
  [{:keys [quantidade]}]
  (= quantidade 0))

(defn valor-total-em-estoque
  [{:keys [quantidade preco]}]
  (* quantidade preco))

(defn valor-total-estoque
  [produtos]
  (->> produtos
       (map valor-total-em-estoque)
       (reduce +)))
(defn total-produto-cadsatrado
  [produtos]
  (->> produtos
       (map :id)
       set
       count))

(defn produtos-em-falta
  [produtos]
  (->> produtos
       (filter estoque-abaixo-minimo?)))

(defn produtos-sem-estoque
  [produtos]
  (->> produtos
       (filter sem-estoque?)
       produto->saida-relatorio))

(defn quantidade-compra
  [{:keys [nome quantidade estoque-minimo]}]
  {:nome nome
   :quantidade-compra (- estoque-minimo quantidade)})

(defn relatorio-compra-produtos
  [produtos]
  (let [produtos-em-falta (produtos-em-falta produtos)]
    (->> produtos-em-falta
         (mapv quantidade-compra))))

(defn resumo-inventario
  [produtos]
  (let [total-produtos (total-produto-cadsatrado produtos)
        valor-total (valor-total-estoque produtos)
        itens-sem-estoque (produtos-sem-estoque produtos)
        itens-estoque-baixo (produtos-em-falta produtos)
        itens-para-reposicao (relatorio-compra-produtos produtos)]
    {:total-produtos total-produtos
     :valor-total-estoque valor-total
     :produtos-sem-estoque itens-sem-estoque
     :produtos-estoque-baixo (produto->saida-relatorio itens-estoque-baixo)
     :produtos-para-reposicao itens-para-reposicao}))


(resumo-inventario produtos)
