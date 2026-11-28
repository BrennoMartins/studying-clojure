(ns advanced-topics.mastering-concurrent-processes-core-async.queues)

;1. O que é uma fila?
;Uma fila é uma estrutura em que os elementos são processados na ordem em que chegam.
;O princípio é FIFO (First In, First Out): o primeiro que entra é o primeiro que sai.

;Imagine uma fila de pedidos em uma lanchonete:
;Pedidos aguardando
;1
;Pedido 1
;2
;Pedido 2
;3
;Pedido 3
;Primeiro a sair
;Último a sair

;2. Canais do core.async como filas
;No core.async, podemos utilizar canais para transportar mensagens entre processos.

;Exemplo:
;(def pedidos (async/chan 3))

;(async/>!! pedidos "Pedido 1")
;(async/>!! pedidos "Pedido 2")
;(async/>!! pedidos "Pedido 3")

;Criamos um canal com buffer de capacidade 3.
;Agora podemos consumir os pedidos:
;(async/<!! pedidos)
;;; "Pedido 1"
;
;(async/<!! pedidos)
;;; "Pedido 2"
;
;(async/<!! pedidos)
;;; "Pedido 3"

;As mensagens são recebidas na ordem em que foram enviadas.

;3. Um consumidor processando os pedidos
;Podemos combinar canais com go-loop:
;(def pedidos (async/chan 3))
;
;(async/go-loop []
;               (let [pedido (async/<! pedidos)]
;                 (println "Processando:" pedido)
;                 (recur)))
;

;E enviar pedidos:
;(async/>!! pedidos "Pedido 1")
;(async/>!! pedidos "Pedido 2")
;(async/>!! pedidos "Pedido 3")
;O processo fica aguardando novos pedidos e os processa um por vez.

;4. O que acontece se houver vários consumidores?
;Podemos ter mais de um processo lendo do mesmo canal.
;Cada mensagem será recebida por apenas um consumidor, não por todos.
;Isso permite distribuir trabalho entre vários processos (workers).
;Por exemplo, dois funcionários podem compartilhar a fila de pedidos: cada pedido é retirado por um deles.

;O que vale guardar deste tópico:
;- Canais permitem comunicação entre processos.
;- Com buffer, mensagens podem aguardar até serem consumidas.
;- A ordem de recebimento é FIFO.
;- Vários consumidores podem compartilhar um canal, dividindo as mensagens entre si.