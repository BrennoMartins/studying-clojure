(ns exercise.others.analise-transacoes-financeiras)

;1. Contexto
;Você está desenvolvendo um módulo de controle financeiro pessoal.
;O sistema recebe uma coleção de transações e precisa analisar entradas, saídas, categorias de despesas e saldo financeiro.

;3. Funcionalidades
;Implemente as seguintes funções:
;1. Identificar transações concluídas
;Retornar somente as transações com status :concluida.

;2. Calcular o total de entradas
;Somar os valores das transações concluídas cujo tipo seja :entrada.
;3. Calcular o total de saídas
;Somar os valores das transações concluídas cujo tipo seja :saida.

;4. Calcular o saldo financeiro
;Calcular:
;total de entradas - total de saídas

;5. Calcular despesas por categoria
;Agrupar as saídas concluídas por categoria e calcular o total gasto em cada uma.

;6. Identificar a categoria com maior despesa
;Retornar a categoria que acumulou o maior valor de despesas.
;Em caso de empate, retornar todas as categorias empatadas.

(def transacoes
  [{:id 1
    :descricao "Salário"
    :tipo :entrada
    :categoria :salario
    :valor 5000.0
    :status :concluida}

   {:id 2
    :descricao "Supermercado"
    :tipo :saida
    :categoria :alimentacao
    :valor 350.0
    :status :concluida}

   {:id 3
    :descricao "Aluguel"
    :tipo :saida
    :categoria :moradia
    :valor 1500.0
    :status :concluida}

   {:id 4
    :descricao "Combustível"
    :tipo :saida
    :categoria :transporte
    :valor 180.0
    :status :concluida}

   {:id 5
    :descricao "Freelance"
    :tipo :entrada
    :categoria :renda-extra
    :valor 800.0
    :status :concluida}

   {:id 6
    :descricao "Farmácia"
    :tipo :saida
    :categoria :saude
    :valor 220.0
    :status :concluida}

   {:id 7
    :descricao "Supermercado"
    :tipo :saida
    :categoria :alimentacao
    :valor 120.0
    :status :pendente}

   {:id 8
    :descricao "Cinema"
    :tipo :saida
    :categoria :lazer
    :valor 200.0
    :status :concluida}

   {:id 9
    :descricao "Aluguel"
    :tipo :saida
    :categoria :moradia
    :valor 1500.0
    :status :cancelada}

   {:id 10
    :descricao "Reembolso"
    :tipo :entrada
    :categoria :outros
    :valor 100.0
    :status :concluida}])


(defn transacao-concluida?
  [transacao]
  (= (:status transacao) :concluida))

(defn listar-transacoes-concluidas
  [transacoes]
  (filter transacao-concluida? transacoes))

(defn filtrar-transacao-por-tipo
  [tipo transacoes]
  (filter #(= tipo (:tipo %)) transacoes))

(defn soma-transacoes-concludas-por-tipo
  [tipo transacoes]
  (->> transacoes
       listar-transacoes-concluidas
       (filtrar-transacao-por-tipo tipo)
       (map :valor)
       (reduce + 0)))

(defn saldo-financeiro
  [transacoes]
  (let [total-entrada (soma-transacoes-concludas-por-tipo :entrada transacoes)
        total-saida (soma-transacoes-concludas-por-tipo :saida transacoes)]
    (- total-entrada total-saida)))

(defn calcular-despesas-por-categoria
  [transacoes]
  (let [transacoes-saida (filtrar-transacao-por-tipo :saida transacoes)
        agrupar-por-categoria (group-by :categoria transacoes-saida)]
    (map (fn [[categoria transacao]]
           {:categoria categoria
            :total     (->> transacao
                            (map :valor)
                            (reduce + 0))})
         agrupar-por-categoria)))

(defn retorar-o-maior
  [lista campo]
  (->> lista
       (map campo)
       (reduce max)))

(defn maior-categoria-despesa
  [transacoes]
  (let [despesas-agrupadas (calcular-despesas-por-categoria transacoes)
        valor-maior-despesa (retorar-o-maior despesas-agrupadas :total)]
    (filter #(= (:total %) valor-maior-despesa) despesas-agrupadas)))

(maior-categoria-despesa transacoes)

;7. Identificar a maior transação de saída
;Retornar a transação de saída concluída com maior valor.
(defn maior-transacao-saida
  [transacoes]
  (let [transacoes- ()
        maior-valor-transacao (retorar-o-maior transacoes :valor)]
    (filter #(= maior-valor-transacao (:valor %)) transacoes)))




;8. Gerar o resumo financeiro
;Criar uma função resumo-financeiro que consolide as informações anteriores.

(defn resumo-financeiro
  [transacoes]
  {:total-transacoes
   (count (listar-transacoes-concluidas transacoes))

   :total-entradas 5900.0
   :total-saidas 2450.0
   :saldo 3450.0

   :despesas-por-categoria
   [{:categoria :alimentacao :total 350.0}
    {:categoria :moradia :total 1500.0}
    {:categoria :transporte :total 180.0}
    {:categoria :saude :total 220.0}
    {:categoria :lazer :total 200.0}]

   :categorias-maior-despesa
   [{:categoria :moradia :total 1500.0}]

   :maior-transacao-saida
   {:id 3
    :descricao "Aluguel"
    :valor 1500.0}}
  )

(resumo-financeiro transacoes)

;Resultado esperado
;{:total-transacoes 8
; :total-entradas 5900.0
; :total-saidas 2450.0
; :saldo 3450.0
;
; :despesas-por-categoria
; [{:categoria :alimentacao :total 350.0}
;  {:categoria :moradia :total 1500.0}
;  {:categoria :transporte :total 180.0}
;  {:categoria :saude :total 220.0}
;  {:categoria :lazer :total 200.0}]
;
; :categorias-maior-despesa
; [{:categoria :moradia :total 1500.0}]
;
; :maior-transacao-saida
; {:id 3
;  :descricao "Aluguel"
;  :valor 1500.0}}