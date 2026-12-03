(ns review.construcao-de-funcoes)

;1. Definindo funções com defn
;Em Clojure, utilizamos defn para definir funções.
;(defn somar [a b]
;  (+ a b))

;A estrutura é:
;(defn nome-da-funcao [parametros]
;  corpo-da-funcao)

;Algumas características importantes:
;- O nome da função deve expressar sua responsabilidade.
;- Os parâmetros ficam entre colchetes.
;- O corpo pode ter várias expressões.
;- O resultado da última expressão é o retorno da função.
;Exemplo:
;(defn calcular-total [preco quantidade]
;  (* preco quantidade))

;Chamando:
;(calcular-total 10 5)
;;; 50

;Docstrings
;Podemos documentar uma função:
;(defn calcular-total
;  "Calcula o valor total de um produto."
;  [preco quantidade]
;  (* preco quantidade))

;Podemos consultar a documentação com:
;(doc calcular-total)

;Exercícios 1
;Crie três funções:
;1. calcular-area-retangulo: recebe largura e altura e retorna a área.
;2. calcular-desconto: recebe preço e percentual de desconto e retorna o valor descontado.
;3. calcular-salario-liquido: recebe salário bruto e descontos e retorna o salário líquido.

;2. Aridade e parâmetros variádicos
;Aridade é a quantidade de argumentos que uma função recebe.
;(defn somar [a b]
;  (+ a b))

;Essa função possui aridade 2.
;Se você chamar:
;(somar 10)

;Receberá um erro porque falta um argumento.
;Múltiplas aridades
;Uma função pode ter diferentes implementações de acordo com a quantidade de argumentos:
;(defn calcular-total
;  ([preco]
;   preco)
;
;  ([preco quantidade]
;   (* preco quantidade)))

;Agora podemos chamar:
;(calcular-total 10)
;;; 10

;(calcular-total 10 5)
;;; 50

;Parâmetros variádicos com &
;Quando não sabemos quantos argumentos serão recebidos, utilizamos &.
;(defn somar-todos [& numeros]
;  (reduce + numeros))

;Chamadas:
;(somar-todos 10 20)
;;; 30

;(somar-todos 10 20 30 40)
;;; 100

;O & captura os argumentos restantes em uma sequência.

;Exercícios 2
;1. Crie uma função maior-numero que receba uma quantidade variável de números e retorne o maior.
;2. Crie uma função calcular-media que receba vários números e calcule a média.
;3. Crie uma função concatenar-nomes que receba vários nomes e retorne uma única string separada por espaços.

;3. apply
;Uma função pode receber argumentos individualmente, mas às vezes temos os argumentos dentro de uma coleção.
;É justamente aí que entra apply.
;(+ 10 20 30)

;É equivalente a:
;(apply + [10 20 30])
;O apply distribui os elementos da coleção como argumentos individuais da função.

;Outro exemplo:
;(def numeros [10 20 30 40])

;(apply max numeros)
;;; 40
;Isso é especialmente útil com funções variádicas.

;Exercícios 3
;1. Dada uma coleção de preços, utilize apply para encontrar o maior preço.
;2. Crie uma função que receba uma coleção de números e utilize apply para calcular a soma.
;3. Crie uma função que receba uma coleção de nomes e utilize apply para chamar uma função que concatene todos eles.
;
;4. Destructuring
;Destructuring permite extrair valores de coleções diretamente nos parâmetros de uma função ou em um let.
;Isso evita ficar acessando os mesmos dados repetidamente.
;Destructuring de vetores
;(defn apresentar-produto [[nome preco]]
;  (str nome " custa R$ " preco))

;Chamada:
;(apresentar-produto ["Arroz" 25])
;;; "Arroz custa R$ 25"

;O primeiro elemento vai para nome, o segundo para preco.
;Destructuring de mapas
;Considere:
;(def produto
;  {:nome "Arroz"
;   :preco 25
;   :quantidade 10})
;
;
;Podemos extrair os campos assim:
;(defn resumo-produto
;  [{:keys [nome preco quantidade]}]
;  {:produto nome
;   :valor-total (* preco quantidade)})

;Chamando:
;(resumo-produto produto)

;Resultado:
;{:produto "Arroz"
; :valor-total 250}
;
;
;Valores padrão com :or
;(defn apresentar-usuario
;  [{:keys [nome idade]
;    :or {idade 18}}]
;  (str nome " tem " idade " anos"))
;
;
;Se o mapa não tiver :idade, será utilizado 18.
;Exercícios 4
;Considere:
(def funcionario
  {:nome "Carlos"
   :salario 5000
   :departamento "TI"
   :ativo true})

;
;1. Crie uma função que receba o mapa usando destructuring e retorne o nome e o departamento.
(defn departamento
  [{:keys [departamento]}]
  departamento)

(departamento funcionario)
;2. Crie uma função que calcule o salário anual.
;3. Crie uma função que receba nome, salário e um campo :bonus, considerando um bônus padrão de zero quando não informado.
;4. Crie uma função que receba um vetor com nome, preço e quantidade e calcule o valor total.