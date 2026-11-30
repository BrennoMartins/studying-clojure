(ns advanced-topics.working-with-jvm.commonly-used-java-classes.date)

;2. Classe Date
;A classe java.util.Date representa um instante no tempo.

;Vamos criar um objeto:
;(import java.util.Date)
;(def agora (Date.))
;Agora temos um objeto Java que representa o momento em que foi criado.

;Podemos consultar sua representação textual:
;(.toString agora)

;Exemplo de resultado:
;Mon Nov 30 08:50:00 BRT 2026
;O resultado exato depende do momento da execução e do ambiente.

;2.1 Criando uma data a partir de milissegundos
;Lembra do System/currentTimeMillis?
;Podemos combinar as duas classes:
;(def timestamp (System/currentTimeMillis))
;(def data (Date. timestamp))
;Isso cria um objeto Date correspondente ao timestamp informado.

;2.2 Comparando datas
;Podemos utilizar métodos Java:
;(def data1 (Date.))
;(Thread/sleep 1000)
;(def data2 (Date.))
;
;(.before data1 data2)
;;; true
;
;(.after data2 data1)
;;; true
;O Thread/sleep pausa a thread por um segundo. Usamos aqui apenas para tornar a diferença entre os instantes perceptível.

;2.3 Extraindo o timestamp
;(.getTime data)
;Retorna os milissegundos desde o Unix epoch.
;Uma observação importante: java.util.Date é uma classe antiga da API Java.
;Em aplicações modernas, geralmente preferimos a API java.time, que oferece classes como LocalDate, LocalDateTime e Instant.
;Diferença entre as classes de data
;Essa distinção é importante:
;Classe	/ Representa	/ Exemplo
;Instant	/ Instante absoluto em UTC	/ Momento exato de um evento 2026-11-30T11:50:00Z
;LocalDate	/ Data sem horário ou fuso	/ 30/11/2026
;LocalDateTime	/ Data e horário sem fuso	/ 30/11/2026 08:50
;ZonedDateTime	/ Data, horário e fuso	/ 30/11/2026 08:50 America/Sao_Paulo

;3. Comparando os principais métodos
;Classe	/ Método	/ Finalidade
;System	/ getProperty	/ Consultar propriedades da JVM
;System	/ getenv	/ Consultar variáveis de ambiente
;System	/ currentTimeMillis	/ Obter timestamp atual
;Date	/ toString	/ Converter data em texto
;Date	/ getTime	/ Obter timestamp
;Date	/ before	/ Verificar se uma data é anterior
;Date	/ after	/ Verificar se uma data é posterior

;4. Vamos experimentar no REPL
;Execute este pequeno exemplo:
;(import java.util.Date)
;
;(def agora (Date.))
;
;(println "Java:" (System/getProperty "java.version"))
;(println "Sistema:" (System/getProperty "os.name"))
;(println "Usuário:" (System/getProperty "user.name"))
;(println "Data:" agora)
;(println "Timestamp:" (.getTime agora))
