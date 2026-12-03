(ns review.controle-de-fluxo)

;5. let: criando bindings locais
;O let permite criar nomes locais para valores.
;(defn calcular-total-com-desconto [preco quantidade desconto]
;  (let [subtotal (* preco quantidade)
;        valor-desconto (* subtotal desconto)
;        total (- subtotal valor-desconto)]
;    total))
;
;
;O let funciona de maneira sequencial: um binding pode utilizar os anteriores.

;Também podemos utilizar destructuring dentro dele:
;(let [{:keys [preco quantidade]} produto]
;  (* preco quantidade))
;
;
;Quando usar?
;
;Quando uma expressão fica grande ou quando precisamos nomear resultados intermediários para deixar o código mais legível.
;Exercícios 5
;1. Crie uma função que calcule o preço de uma compra com subtotal, desconto e valor final.
;2. Crie uma função que receba preço e quantidade e calcule o total, o desconto de 10% e o total final, utilizando nomes intermediários.
;3. Crie uma função que receba uma lista de produtos e calcule o valor total do inventário utilizando let para organizar os resultados intermediários.
;
;6. Condicionais: if, when e cond
;Essas estruturas controlam o fluxo de execução.
;if
;Utilizado quando temos duas possibilidades.
;(defn verificar-estoque [quantidade]
;  (if (pos? quantidade)
;    "Disponível"
;    "Indisponível"))
;
;
;Estrutura:
;(if condicao
;  resultado-se-verdadeiro
;  resultado-se-falso)
;
;
;when
;Utilizado quando queremos executar algo somente se uma condição for verdadeira, sem precisar de um else.
;(defn verificar-estoque [quantidade]
;  (when (zero? quantidade)
;    "Produto sem estoque"))
;
;
;O when retorna nil se a condição não for verdadeira.
;cond
;Utilizado quando temos várias condições.
;(defn classificar-estoque [quantidade]
;  (cond
;    (zero? quantidade) "Sem estoque"
;    (< quantidade 5) "Estoque baixo"
;    (< quantidade 10) "Estoque moderado"
;    :else "Estoque adequado"))
;O :else funciona como condição padrão porque é truthy.

;Exercícios 6
;1. Crie uma função que classifique uma pessoa como menor ou maior de idade.
;2. Crie uma função que classifique um produto como sem estoque, estoque baixo ou estoque adequado.
;3. Crie uma função que classifique uma venda:
;- Menor que R$ 50: pequena.
;- Entre R$ 50 e R$ 200: média.
;- Acima de R$ 200: grande.
;4. Crie uma função que retorne uma mensagem somente quando o estoque estiver zerado.
;
;7. if-let, when-let, if-some e when-some
;Essas estruturas combinam uma condição com a criação de um binding.
;
;São bastante úteis quando trabalhamos com mapas e valores que podem estar ausentes.
;if-let
;(defn buscar-produto [produtos id]
;  (if-let [produto (get produtos id)]
;    produto
;    "Produto não encontrado"))

;Se o resultado for truthy, o valor fica disponível dentro do ramo verdadeiro.
;Atenção: nil e false são considerados falsos.

;when-let
;(defn mostrar-produto [produto]
;  (when-let [nome (:nome produto)]
;    (str "Produto: " nome)))

;Não possui ramo alternativo.
;if-some e when-some
;A diferença importante é que essas estruturas verificam especificamente se o valor não é nil.
;
;Por exemplo:
;(if-let [valor false]
;  "Encontrado"
;  "Não encontrado")
;;; "Não encontrado"
;
;
;Já:
;(if-some [valor false]
;  "Encontrado"
;  "Não encontrado")
;;; "Encontrado"
;
;
;Isso é útil quando false é um valor válido no seu domínio.
;Exercícios 7
;1. Crie uma função que procure um produto em um mapa pelo ID e retorne uma mensagem quando não encontrar.
;2. Crie uma função que receba um usuário e retorne seu nome somente se ele estiver presente.
;3. Crie uma função que receba um mapa de configurações com a chave :habilitado, considerando que false é um valor válido e diferente de uma configuração ausente.
;4. Crie uma função que gere uma mensagem de boas-vindas quando existir um nome de usuário.
;
;8. and, or e valores truthy/falsy
;Em Clojure, apenas dois valores são falsy:
;- false
;- nil
;Todo o restante é truthy, inclusive:
;- 0
;- ""
;- []
;- {}
;and
;Retorna o primeiro valor falsy encontrado ou o último valor quando todos são truthy.
;(and true true "OK")
;;; "OK"
;
;(and true nil "OK")
;;; nil
;
;
;or
;Retorna o primeiro valor truthy encontrado ou o último valor, caso nenhum seja truthy.
;(or nil false "Padrão")
;;; "Padrão"
;
;(or nil "Encontrado")
;;; "Encontrado"
;
;
;Um uso comum é fornecer valores padrão:
;(defn nome-exibicao [usuario]
;  (or (:nome usuario) "Usuário desconhecido"))
;
;
;Exercícios 8
;1. Crie uma função que verifique se um usuário está ativo e possui e-mail cadastrado, utilizando and.
;2. Crie uma função que retorne o nome de um usuário ou "Anônimo" quando não existir.
;3. Crie uma função que retorne o primeiro telefone disponível entre :telefone-principal e :telefone-secundario.
;4. Explique, testando no REPL, o que acontece quando você utiliza or com 0, false, nil e uma string vazia.