(ns advanced-topics.working-with-jvm.clojure-jar)

;Aula 3 — clojure.jar e Clojure App JARs
;1. O que é o clojure.jar?
;Até agora vimos que o Clojure compila seu código para bytecode da JVM.
;Mas existe uma pergunta importante: quem entende o código Clojure e faz essa compilação?
;A resposta é: o próprio runtime do Clojure.

;O arquivo clojure.jar contém a implementação da linguagem Clojure para a JVM, incluindo componentes necessários para ler, compilar e executar código Clojure.

;Uma analogia:
;- A JVM é o ambiente de execução.
;- O clojure.jar fornece a implementação da linguagem Clojure nesse ambiente.
;- Seu código é a aplicação que utiliza essa implementação.
;Sua aplicação Clojure
;Seu código e suas regras de negócio
;clojure.jar
;Implementação da linguagem Clojure
;JVM
;Ambiente de execução
;Uma observação: em projetos modernos, normalmente você não precisa baixar e gerenciar manualmente esse JAR.
; Ferramentas como Clojure CLI e Leiningen resolvem as dependências para você.

;2. O que é um Clojure App JAR?
;Agora imagine que desenvolvemos uma aplicação financeira em Clojure.
;
;Temos:
;controle-financeiro/
;├── src/
;│   └── controle_financeiro/
;│       ├── core.clj
;│       └── calculos.clj
;└── deps.edn

;O arquivo core.clj contém o ponto de entrada:
;(ns controle-financeiro.core)
;
;(defn -main [& args]
;  (println "Sistema financeiro iniciado!")
;  (println "Argumentos recebidos:" args))
;
;
;Observe o nome -main.
;Ele é uma convenção utilizada para identificar a função de entrada de uma aplicação Clojure.

;Podemos executá-la pelo Clojure CLI:
;clojure -M -m controle-financeiro.core

;O resultado será:
;Sistema financeiro iniciado!
;Argumentos recebidos: nil

;3. Como transformar isso em um JAR?
;Podemos empacotar a aplicação para distribuição.
;Uma configuração comum é utilizar o alias :uberjar no deps.edn, com uma ferramenta de empacotamento como tools.build.

;O resultado será um JAR que reúne:
;- Classes compiladas da aplicação;
;- Código e recursos necessários;
;- Dependências necessárias para execução, conforme a configuração do empacotamento.
;Chamamos esse tipo de pacote de uberjar.

;A diferença é importante:
;Arquivo	/ Finalidade
;clojure.jar	/ Implementação da linguagem Clojure
;JAR comum	/ Empacota classes e recursos de uma aplicação
;Uberjar	/ Empacota a aplicação junto com suas dependências

;4. Como executar a aplicação empacotada?
;Um JAR executável pode ser iniciado com:
;java -jar controle-financeiro.jar
;Para isso, ele precisa ter um manifesto configurado com a classe de entrada adequada.

;No caso de uma aplicação Clojure, o processo de empacotamento precisa preparar corretamente essa entrada e as dependências do runtime.
;
;5. Comparando com o mundo Java
;Como você já trabalha com Spring Boot, pense na seguinte comparação:
;Java / Spring Boot	x Clojure
;Código Java compilado	x Código Clojure compilado
;Bibliotecas Maven/Gradle	x Dependências do deps.edn
;JAR executável	x JAR executável
;Método main	x Função -main
;JVM	x JVM

;O conceito de distribuição é bastante parecido. O que muda é como cada linguagem organiza seu código e prepara a aplicação para execução.

;O que guardar desta aula?
;1. clojure.jar contém a implementação do Clojure para a JVM.
;2. Uma aplicação Clojure pode ser empacotada em um JAR.
;3. Um uberjar inclui a aplicação e suas dependências.
;4. A função -main é a convenção de entrada de aplicações Clojure.
;5. A aplicação empacotada pode ser executada pela JVM.