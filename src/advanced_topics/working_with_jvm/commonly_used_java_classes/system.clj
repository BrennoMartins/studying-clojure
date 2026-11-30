(ns advanced-topics.working-with-jvm.commonly-used-java-classes.system)

;1. Classe System
;A classe java.lang.System fornece acesso a recursos do ambiente em que a aplicação está sendo executada.
;Ela é muito utilizada para consultar propriedades do sistema, variáveis de ambiente, horário e saída do programa.
;Uma vantagem: java.lang é importado automaticamente, então não precisamos declarar um import para System.

;1.1 Consultando a versão do Java
;Em Java:
;System.getProperty("java.version");
;Em Clojure:
;(System/getProperty "java.version")
;Isso retorna uma String com a versão do Java utilizada pela JVM.

;Outras propriedades úteis:
(System/getProperty "os.name")
(System/getProperty "user.name")
(System/getProperty "user.home")
(System/getProperty "user.dir")
;Essas propriedades permitem descobrir, por exemplo, o sistema operacional e o diretório de trabalho da aplicação.

;1.2 Variáveis de ambiente
;Imagine que você tenha uma variável de ambiente chamada DATABASE_URL.

;Em Java:
;System.getenv("DATABASE_URL");
;
;
;Em Clojure:
(System/getenv "DATABASE_URL")
;Isso é bastante útil para acessar configurações externas, como credenciais e endereços de serviços.

;Atenção à diferença:
;Método	/ O que consulta
;System/getProperty	/ Propriedades da JVM
;System/getenv	/ Variáveis de ambiente do sistema operacional

;1.3 Horário atual
;Também podemos consultar o horário em milissegundos:
;(System/currentTimeMillis)
;O resultado representa a quantidade de milissegundos desde 1º de janeiro de 1970 (Unix epoch).