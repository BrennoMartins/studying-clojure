(ns exercise.others.controle-estoque-inventario-cgpt)

(def produtos
  [{:id 1 :nome "Arroz" :quantidade 10 :estoque-minimo 5 :preco 25.0}
   {:id 2 :nome "Feijão" :quantidade 3 :estoque-minimo 5 :preco 8.0}
   {:id 3 :nome "Macarrão" :quantidade 0 :estoque-minimo 4 :preco 6.0}
   {:id 4 :nome "Óleo" :quantidade 8 :estoque-minimo 3 :preco 7.5}
   {:id 5 :nome "Açúcar" :quantidade 2 :estoque-minimo 6 :preco 4.5}])

;; Regras de negócio

(defn estoque-abaixo-minimo?
  [{:keys [quantidade estoque-minimo]}]
  (< quantidade estoque-minimo))

(defn sem-estoque?
  [{:keys [quantidade]}]
  (zero? quantidade))

(defn valor-produto-em-estoque
  [{:keys [quantidade preco]}]
  (* quantidade preco))

(defn quantidade-necessaria-para-reposicao
  [{:keys [quantidade estoque-minimo]}]
  (- estoque-minimo quantidade))

;; Transformações

(defn produto->resumo
  [{:keys [id nome]}]
  {:id id
   :nome nome})

(defn produto->reposicao
  [{:keys [id nome] :as produto}]
  {:id id
   :nome nome
   :quantidade-compra
   (quantidade-necessaria-para-reposicao produto)})

;; Consultas sobre o estoque
(defn produtos-em-falta
  [produtos]
  (filter estoque-abaixo-minimo? produtos))

(defn produtos-sem-estoque
  [produtos]
  (->> produtos
       (filter sem-estoque?)
       (mapv produto->resumo)))

(defn valor-total-estoque
  [produtos]
  (->> produtos
       (map valor-produto-em-estoque)
       (reduce + 0)))

(defn total-produtos-cadastrados
  [produtos]
  (->> produtos
       (map :id)
       set
       count))

(defn produtos-para-reposicao
  [produtos]
  (->> produtos
       produtos-em-falta
       (mapv produto->reposicao)))

;; Resumo geral

(defn resumo-inventario
  [produtos]
  (let [itens-estoque-baixo (produtos-em-falta produtos)]
    {:total-produtos
     (total-produtos-cadastrados produtos)

     :valor-total-estoque
     (valor-total-estoque produtos)

     :produtos-sem-estoque
     (produtos-sem-estoque produtos)

     :produtos-estoque-baixo
     (mapv produto->resumo itens-estoque-baixo)

     :produtos-para-reposicao
     (mapv produto->reposicao itens-estoque-baixo)}))

;; Execução

(resumo-inventario produtos)
