(ns review.funcoes-como-abstracoes)

;9. Funções como valores, fn e funções anônimas
;Em Clojure, funções são valores de primeira classe.
;
;Isso significa que podemos:
;- Armazenar funções em variáveis.
;- Passar funções como argumentos.
;- Retornar funções de outras funções.
;- Criar funções dinamicamente.
;Usando fn
;(def multiplicar
;  (fn [a b]
;    (* a b)))
;
;
;Chamada:
;(multiplicar 10 5)
;;; 50
;
;
;Funções anônimas
;Podemos criar funções sem dar um nome:
;(fn [x]
;  (* x 2))
;
;
;Também existe uma sintaxe reduzida:
;#(* % 2)
;
;
;O % representa o primeiro argumento.
;
;Para múltiplos argumentos:
;#(+ %1 %2)
;
;
;O %1 representa o primeiro argumento e %2 o segundo.
;
;Exemplo:
;(map #(* % 2) [1 2 3 4])
;;; (2 4 6 8)
;
;
;Exercícios 9
;1. Crie uma função anônima que receba um número e retorne seu quadrado.
;2. Utilize map com uma função anônima para dobrar todos os valores de um vetor.
;3. Utilize filter com uma função anônima para encontrar números pares.
;4. Crie uma função que receba outra função como argumento e aplique essa função a dois números.
;
;10. Closures: funções que carregam contexto
;Uma closure acontece quando uma função interna consegue acessar bindings do ambiente em que foi criada, mesmo depois de a função externa ter terminado.
;
;Exemplo:
;(defn criar-multiplicador [fator]
;  (fn [numero]
;    (* numero fator)))
;
;
;Agora:
;(def dobrar (criar-multiplicador 2))
;(def triplicar (criar-multiplicador 3))
;
;(dobrar 10)
;;; 20
;
;(triplicar 10)
;;; 30
;
;
;Cada função retornada mantém acesso ao seu próprio fator.
;
;Isso é bastante poderoso para criar funções configuráveis.
;Exercícios 10
;1. Crie uma função criar-desconto que receba um percentual e retorne uma função que aplique esse desconto a um preço.
;2. Crie uma função criar-saudacao que receba uma saudação e retorne uma função que receba um nome.
;3. Crie uma função criar-validador-minimo que receba um valor mínimo e retorne uma função que valide se outro número é maior ou igual a ele.