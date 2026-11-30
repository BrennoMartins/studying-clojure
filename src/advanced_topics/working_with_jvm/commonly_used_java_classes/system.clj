;(ns advanced-topics.working-with-jvm.commonly-used-java-classes.system)
;
;1. Classe System
;A classe java.lang.System fornece acesso a recursos do ambiente em que a aplicação está sendo executada.
;
;Ela é muito utilizada para consultar propriedades do sistema, variáveis de ambiente, horário e saída do programa.
;
;Uma vantagem: java.lang é importado automaticamente, então não precisamos declarar um import para System.
;1.1 Consultando a versão do Java
;Em Java:
;System.getProperty("java.version");
;
;
;Em Clojure:
;(System/getProperty "java.version")
;
;
;Isso retorna uma String com a versão do Java utilizada pela JVM.
;
;Outras propriedades úteis:
;(System/getProperty "os.name")
;(System/getProperty "user.name")
;(System/getProperty "user.home")
;(System/getProperty "user.dir")
;
;
;Essas propriedades permitem descobrir, por exemplo, o sistema operacional e o diretório de trabalho da aplicação.
;1.2 Variáveis de ambiente
;Imagine que você tenha uma variável de ambiente chamada DATABASE_URL.
;
;Em Java:
;System.getenv("DATABASE_URL");
;
;
;Em Clojure:
;(System/getenv "DATABASE_URL")
;
;
;Isso é bastante útil para acessar configurações externas, como credenciais e endereços de serviços.
;
;Atenção à diferença:
;Método	O que consulta
;System/getProperty	Propriedades da JVM
;System/getenv	Variáveis de ambiente do sistema operacional
;
;1.3 Horário atual
;Também podemos consultar o horário em milissegundos:
;(System/currentTimeMillis)
;
;
;O resultado representa a quantidade de milissegundos desde 1º de janeiro de 1970 (Unix epoch).
;
;2. Classe Date
;A classe java.util.Date representa um instante no tempo.
;
;Vamos criar um objeto:
;(import java.util.Date)
;
;(def agora (Date.))
;
;
;Agora temos um objeto Java que representa o momento em que foi criado.
;
;Podemos consultar sua representação textual:
;(.toString agora)
;
;
;Exemplo de resultado:
;Mon Nov 30 08:50:00 BRT 2026
;
;
;O resultado exato depende do momento da execução e do ambiente.
;2.1 Criando uma data a partir de milissegundos
;Lembra do System/currentTimeMillis?
;
;Podemos combinar as duas classes:
;(def timestamp (System/currentTimeMillis))
;
;(def data (Date. timestamp))
;
;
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
;
;
;O Thread/sleep pausa a thread por um segundo. Usamos aqui apenas para tornar a diferença entre os instantes perceptível.
;2.3 Extraindo o timestamp
;(.getTime data)
;
;
;Retorna os milissegundos desde o Unix epoch.
;
;Uma observação importante: java.util.Date é uma classe antiga da API Java. Em aplicações modernas, geralmente preferimos a API java.time, que oferece classes como LocalDate, LocalDateTime e Instant.
;
;3. Comparando os principais métodos
;Classe	Método	Finalidade
;System	getProperty	Consultar propriedades da JVM
;System	getenv	Consultar variáveis de ambiente
;System	currentTimeMillis	Obter timestamp atual
;Date	toString	Converter data em texto
;Date	getTime	Obter timestamp
;Date	before	Verificar se uma data é anterior
;Date	after	Verificar se uma data é posterior
;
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
;
;
;Você acabou de utilizar duas classes Java diretamente pelo Clojure.