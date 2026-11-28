(ns advanced-topics.mastering-concurrent-processes-core-async.alts)

;1. Qual problema o alts!! resolve?
;Imagine que nossa máquina de hot dog recebe moedas por um canal, mas também precisa receber comandos para encerrar o funcionamento por outro canal.

;Temos dois canais:
;(def moedas (async/chan))
;(def comandos (async/chan))
;Como o processo pode esperar pelos dois canais ao mesmo tempo?
;É justamente isso que alts!! resolve.

;2. Como funciona?
;O alts!! recebe uma coleção de operações de canais e aguarda até que uma delas esteja pronta.

;Exemplo:
;(async/alts!! [moedas comandos])
;O retorno é um vetor com dois elementos:
;[valor-recebido canal-utilizado]
;Ou seja, ele informa tanto o valor recebido quanto de qual canal veio.

;3. Exemplo prático
;(let [[valor canal] (async/alts!! [moedas comandos])]
;  (if (= canal moedas)
;    (println "Recebi moedas:" valor)
;    (println "Recebi comando:" valor)))

;Imagine os seguintes cenários:
;Cenário A — Chegou uma moeda
;Canal moedas
;Valor: 2
;Resultado: Recebi moedas: 2

;Cenário B — Chegou um comando
;Canal comandos
;Valor: :encerrar
;Resultado: Recebi comando: :encerrar

;4. E dentro de um go?
;Aqui existe uma diferença importante:
;Fora de go	Dentro de go
;alts!!	alts!
;Bloqueia a thread	Estaciona o processo

;Exemplo dentro de um go:
;(async/go
;  (let [[valor canal] (async/alts! [moedas comandos])]
;    (println valor canal)))

;Regra para guardar:
;- alts!!: operação bloqueante.
;- alts!: operação de estacionamento, usada dentro de go.

;O alts!! também pode receber opções, como :default para não esperar por nenhum canal e :priority true para priorizar a ordem das operações.

;A ideia central é: quando você precisa esperar por mensagens de vários canais, pode usar alts!! ou alts! para selecionar aquele que estiver pronto.