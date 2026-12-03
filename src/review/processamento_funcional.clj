(ns review.processamento-funcional)

;11. map, filter, remove, reduce e outras abstrações
;Esse é um dos blocos mais importantes do capítulo.
;
;Em vez de percorrer coleções manualmente, podemos utilizar funções que expressam diretamente o que queremos fazer.
;
;Considere:
;(def numeros [1 2 3 4 5 6])
;
;
;map: transformar todos os elementos
;(map inc numeros)
;;; (2 3 4 5 6 7)
;
;
;Para cada elemento, executa a função recebida.
;filter: selecionar elementos
;(filter even? numeros)
;;; (2 4 6)
;
;
;Mantém os elementos que satisfazem o predicado.
;remove: remover elementos
;(remove even? numeros)
;;; (1 3 5)
;
;
;Remove os elementos que satisfazem o predicado.
;reduce: acumular resultados
;(reduce + numeros)
;;; 21
;
;
;O reduce percorre a coleção acumulando um resultado.
;
;Podemos informar um valor inicial:
;(reduce + 100 numeros)
;;; 121
;
;
;Também podemos usar uma função personalizada:
;(reduce
;  (fn [acumulador numero]
;    (+ acumulador numero))
;  0
;  numeros)
;
;
;Outras funções importantes
;Função	Finalidade
;some	Verifica se algum elemento satisfaz uma condição
;every?	Verifica se todos satisfazem uma condição
;take	Obtém os primeiros elementos
;drop	Descarta os primeiros elementos
;take-while	Obtém elementos enquanto uma condição for verdadeira
;drop-while	Descarta elementos enquanto uma condição for verdadeira
;sort	Ordena uma coleção
;sort-by	Ordena com base em uma propriedade ou função
;concat	Concatena sequências
;into	Insere elementos em uma coleção de destino
;zipmap	Combina duas sequências em um mapa
;range	Gera uma sequência numérica
;repeat	Repete um valor
;
;Exercícios 11
;Considere:
;(def produtos
;  [{:nome "Arroz" :preco 25 :quantidade 10}
;   {:nome "Feijão" :preco 8 :quantidade 3}
;   {:nome "Macarrão" :preco 6 :quantidade 15}
;   {:nome "Óleo" :preco 7 :quantidade 2}
;   {:nome "Açúcar" :preco 5 :quantidade 8}])
;
;
;1. Utilize map para retornar apenas os nomes dos produtos.
;2. Utilize filter para encontrar produtos com estoque inferior a 5.
;3. Utilize remove para remover produtos sem estoque.
;4. Utilize reduce para calcular o valor total do inventário.
;5. Utilize some para verificar se existe algum produto com preço superior a 20.
;6. Utilize every? para verificar se todos os produtos possuem quantidade maior que zero.
;7. Utilize sort-by para ordenar os produtos pelo preço.
;8. Utilize take para obter os três primeiros produtos.
;9. Utilize zipmap para criar um mapa relacionando IDs e nomes de produtos.
;
;12. Composição de funções: comp, partial, complement e juxt
;Esse bloco fecha a revisão das abstrações funcionais.
;comp
;Combina funções. A execução acontece da direita para a esquerda.
;(def calcular-dobro-e-somar-10
;  (comp
;    #(+ % 10)
;    #(* % 2)))
;
;
;Chamando:
;(calcular-dobro-e-somar-10 5)
;;; 20
;
;
;Primeiro multiplica por 2, depois soma 10.
;partial
;Cria uma nova função fixando alguns argumentos.
;(def multiplicar-por-10
;  (partial * 10))
;
;
;Chamando:
;(multiplicar-por-10 5)
;;; 50
;
;
;complement
;Cria o inverso de uma função predicativa.
;(def impar?
;  (complement even?))
;
;
;Chamando:
;(impar? 3)
;;; true
;
;
;juxt
;Aplica várias funções aos mesmos argumentos e retorna os resultados em um vetor.
;(def analisar-numero
;  (juxt inc dec #(* % 2)))
;
;
;Chamando:
;(analisar-numero 10)
;;; [11 9 20]
;
;
;Exercícios 12
;1. Utilize partial para criar uma função que aplique um desconto fixo de 10%.
;2. Utilize complement para criar uma função que identifique números ímpares.
;3. Utilize comp para criar uma função que receba um número, dobre seu valor e depois subtraia 5.
;4. Utilize juxt para criar uma função que receba um produto e retorne seu nome, preço e quantidade.
;
;Resumo de consulta rápida
;Este é o vocabulário que quero que você consiga reconhecer naturalmente ao programar.
;Quando você precisa...	Pense em...
;Definir uma função	defn
;Receber vários argumentos	&
;Distribuir uma coleção como argumentos	apply
;Extrair valores de mapas/vetores	Destructuring
;Criar valores intermediários	let
;Escolher entre caminhos	if, cond
;Executar algo condicionalmente	when
;Tratar valores ausentes	if-let, when-let, if-some
;Combinar condições	and, or
;Criar funções sem nome	fn, #()
;Criar funções configuráveis	Closures
;Transformar coleções	map
;Filtrar coleções	filter, remove
;Acumular resultados	reduce
;Verificar condições	some, every?
;Compor funções	comp
;Fixar argumentos	partial
;Inverter predicados	complement
;Aplicar várias funções	juxt
;Encadear transformações	->, ->>