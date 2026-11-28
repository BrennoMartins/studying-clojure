(ns advanced-topics.mastering-concurrent-processes-core-async.process-pipelines)

;Vamos para o último tópico principal do capítulo 11: Process Pipelines (Pipelines de Processamento).
;A ideia é conectar vários processos assíncronos, em que a saída de um processo alimenta o próximo.
;Cada processo tem uma responsabilidade e se comunica com os demais por canais.

;2. Implementando um pipeline simples
;Vamos criar três etapas:
;(require '[clojure.core.async :as async])
;
;(def entrada (async/chan))
;(def validados (async/chan))
;(def resultados (async/chan))
;
;
;Etapa 1 — Validar pedidos
;(async/go-loop []
;  (let [pedido (async/<! entrada)]
;    (when pedido
;      (when (pos? (:quantidade pedido))
;        (async/>! validados pedido))
;      (recur))))
;

;Etapa 2 — Calcular o total
;(async/go-loop []
;  (let [pedido (async/<! validados)]
;    (when pedido
;      (let [total (* (:quantidade pedido)
;                     (:preco pedido))]
;        (async/>! resultados
;                  (assoc pedido :total total)))
;      (recur))))
;

;Etapa 3 — Consumir o resultado
;(async/go-loop []
;  (let [resultado (async/<! resultados)]
;    (when resultado
;      (println "Pedido processado:" resultado)
;      (recur))))
;
;
;Enviando um pedido:
;(async/>!! entrada
;           {:produto "Arroz"
;            :quantidade 2
;            :preco 25.0})
;
;
;Resultado esperado:
;Pedido processado:
;{:produto "Arroz"
; :quantidade 2
; :preco 25.0
; :total 50.0}

;Observação: esse é um exemplo didático.
; Para encerrar corretamente os processos, precisamos fechar os canais (close!) e tratar o retorno nil da leitura.
; Também seria necessário definir como propagar erros de validação.

;3. O que são pipeline e pipeline-async?
;O core.async oferece funções que ajudam a montar pipelines sem precisar escrever manualmente todos os loops:
;- pipeline: distribui transformações síncronas entre processos.
;- pipeline-blocking: permite transformações que fazem operações bloqueantes.
;- pipeline-async: permite etapas assíncronas que controlam quando entregar o resultado.
;Essas funções são úteis quando temos fluxos maiores e queremos controlar paralelismo e processamento.

;4. O que você deve guardar do capítulo?
;Conceito	Finalidade
;chan	Comunicação entre processos
;go	Processo assíncrono
;go-loop	Processo assíncrono repetitivo
;<! / >!	Receber e enviar estacionando o processo
;<!! / >!!	Receber e enviar bloqueando a thread
;alts! / alts!!	Esperar operações em múltiplos canais
;thread	Executar trabalho em uma thread dedicada
;pipeline	Conectar etapas de processamento