# Glossário de Clojure --- Capítulo 4

Referência rápida dos conceitos e funções dos 12 blocos da aula de
revisão.

## 1. Definição de funções

### `defn`

Define uma função nomeada.

``` clojure
(defn somar [a b]
  (+ a b))
```

### Docstring

Documentação colocada após o nome da função. Pode ser consultada com
`(doc nome-da-funcao)`.

``` clojure
(defn somar
  "Soma dois números."
  [a b]
  (+ a b))
```

### Aridade

Quantidade de argumentos que uma função recebe.

### Múltiplas aridades

Permitem comportamentos diferentes conforme a quantidade de argumentos.

``` clojure
(defn total
  ([preco] preco)
  ([preco quantidade] (* preco quantidade)))
```

### `&` --- parâmetros variádicos

Captura os argumentos restantes em uma sequência.

``` clojure
(defn somar-todos [& numeros]
  (reduce + numeros))
```

## 2. Aplicação de funções

### `apply`

Aplica uma função usando os elementos de uma coleção como argumentos
separados.

``` clojure
(apply + [10 20 30]) ; 60
```

Útil quando os argumentos estão reunidos em uma coleção, mas a função
espera argumentos individuais.

## 3. Destructuring

Destructuring extrai valores de mapas ou vetores diretamente em
parâmetros ou bindings.

### Destructuring de vetor

``` clojure
(defn apresentar-produto [[nome preco]]
  (str nome " custa " preco))
```

### Destructuring de mapa com `:keys`

``` clojure
(defn resumo-produto [{:keys [nome preco quantidade]}]
  {:nome nome :total (* preco quantidade)})
```

### `:or`

Define valores padrão para chaves ausentes ou associadas a `nil`.

``` clojure
(defn apresentar [{:keys [nome idade]
                   :or {idade 18}}]
  (str nome " tem " idade " anos"))
```

## 4. Bindings locais

### `let`

Cria bindings locais. Eles são avaliados em sequência e podem utilizar
os anteriores.

``` clojure
(let [subtotal (* preco quantidade)
      desconto (* subtotal 0.1)
      total (- subtotal desconto)]
  total)
```

Use para nomear resultados intermediários, evitar repetição e melhorar a
legibilidade. Também aceita destructuring.

## 5. Controle de fluxo

### `if`

Escolhe entre dois caminhos: ramo verdadeiro e ramo falso.

``` clojure
(if (pos? quantidade) "Disponível" "Indisponível")
```

### `when`

Executa o corpo quando a condição é verdadeira. Não possui ramo
alternativo; retorna `nil` quando a condição é falsa.

``` clojure
(when (zero? quantidade) "Sem estoque")
```

### `cond`

Testa condições em ordem e executa o resultado da primeira condição
verdadeira.

``` clojure
(cond
  (zero? quantidade) "Sem estoque"
  (< quantidade 5) "Estoque baixo"
  :else "Estoque adequado")
```

`:else` é uma convenção: por ser truthy, funciona como condição padrão.

### `if-let`

Avalia uma expressão, associa o resultado a um nome e testa se ele é
truthy. `nil` e `false` são falsy.

``` clojure
(if-let [produto (get produtos id)]
  produto
  "Não encontrado")
```

### `when-let`

Versão de `if-let` sem ramo alternativo.

### `if-some`

Parecido com `if-let`, mas considera presente qualquer valor que não
seja `nil`, inclusive `false`.

### `when-some`

Versão de `if-some` sem ramo alternativo.

## 6. Truthy, falsy e operadores lógicos

Somente `false` e `nil` são falsy em Clojure. `0`, `""`, `[]` e `{}` são
truthy.

### `and`

Retorna o primeiro valor falsy encontrado; se todos forem truthy,
retorna o último valor.

``` clojure
(and true true "OK") ; "OK"
```

### `or`

Retorna o primeiro valor truthy; se nenhum for truthy, retorna o último
valor.

``` clojure
(or nil false "Padrão") ; "Padrão"
```

Atenção: `false` também faz `or` procurar o próximo valor.

## 7. Funções como valores

Funções são valores de primeira classe: podem ser armazenadas, passadas
como argumentos e retornadas por outras funções.

### `fn`

Cria uma função anônima.

``` clojure
(fn [x] (* x 2))
```

### `#()`

Sintaxe curta para funções anônimas.

``` clojure
#(* % 2)
#(+ %1 %2)
```

`%` representa o primeiro argumento; `%1`, `%2` etc. representam
argumentos por posição. Prefira `fn` quando a forma curta ficar pouco
clara.

## 8. Closures

Uma closure é uma função que mantém acesso aos bindings do ambiente
léxico em que foi criada, mesmo depois que a função externa terminou.

``` clojure
(defn criar-multiplicador [fator]
  (fn [numero] (* numero fator)))

(def dobrar (criar-multiplicador 2))
(dobrar 10) ; 20
```

Útil para criar funções configuráveis que carregam contexto, como
percentual de desconto ou limite de validação.

## 9. Abstrações para coleções

### `map`

Aplica uma função a cada elemento e produz os resultados. Use para
transformar.

``` clojure
(map inc [1 2 3]) ; (2 3 4)
```

### `filter`

Mantém elementos cujo predicado retorna truthy. Use para selecionar.

### `remove`

Mantém elementos cujo predicado retorna falsy. Use para remover os que
satisfazem o predicado.

### `reduce`

Acumula um resultado aplicando uma função ao acumulador e ao próximo
elemento. Pode receber um valor inicial.

``` clojure
(reduce + [1 2 3 4]) ; 10
(reduce + 100 [1 2 3]) ; 106
```

### `some`

Verifica se algum elemento produz um valor truthy com o predicado.
Retorna esse valor ou `nil`.

### `every?`

Verifica se o predicado é truthy para todos os elementos.

### `take`

Retorna os primeiros N elementos.

### `drop`

Descarta os primeiros N elementos.

### `take-while`

Retorna elementos desde o início enquanto o predicado for verdadeiro;
para no primeiro que não satisfizer.

### `drop-while`

Descarta elementos desde o início enquanto o predicado for verdadeiro;
retorna o restante a partir do primeiro que não satisfizer.

### `sort`

Ordena elementos pela ordenação padrão ou por uma função de comparação.

### `sort-by`

Ordena elementos usando uma chave ou função aplicada a cada elemento.
Útil para ordenar mapas por uma propriedade.

### `concat`

Concatena sequências.

### `into`

Insere elementos de uma coleção/seqüência em uma coleção de destino,
preservando o tipo da coleção de destino.

``` clojure
(into [] (map inc [1 2 3])) ; [2 3 4]
```

### `zipmap`

Combina duas sequências para criar um mapa de chaves e valores.

``` clojure
(zipmap [:a :b] [10 20]) ; {:a 10, :b 20}
```

### `range`

Gera uma sequência numérica. `(range 5)` produz 0 a 4; `(range 2 5)`
produz 2 a 4.

### `repeat`

Gera uma sequência com um valor repetido. `(repeat 3 "oi")` produz três
ocorrências de `"oi"`.

## 10. Composição e adaptação de funções

### `comp`

Compõe funções. A função mais à direita é aplicada primeiro.

``` clojure
(def dobrar-e-somar
  (comp #(+ % 10) #(* % 2)))
(dobrar-e-somar 5) ; 20
```

### `partial`

Fixa um ou mais argumentos iniciais e retorna uma nova função.

``` clojure
(def multiplicar-por-10 (partial * 10))
(multiplicar-por-10 5) ; 50
```

### `complement`

Retorna uma função que inverte o resultado truthy/falsy de um predicado.

``` clojure
(def impar? (complement even?))
```

### `juxt`

Aplica várias funções aos mesmos argumentos e retorna os resultados em
um vetor.

``` clojure
(def analisar (juxt inc dec #(* % 2)))
(analisar 10) ; [11 9 20]
```

## 11. Threading macros

### `->` --- thread-first

Insere o valor encadeado como primeiro argumento da próxima forma.

### `->>` --- thread-last

Insere o valor encadeado como último argumento da próxima forma.

Regra prática: observe em qual posição a função espera receber o valor.

### `some->` e `some->>`

Como `->` e `->>`, mas interrompem o encadeamento e retornam `nil`
quando o valor encadeado se torna `nil`.

### `cond->` e `cond->>`

Aplicam transformações somente quando as condições correspondentes são
verdadeiras.

## 12. Predicados e funções auxiliares

  Função                               Finalidade
  ------------------------------------ ----------------------------------------------------------
  `even?`, `odd?`                      Verificam se um número é par ou ímpar
  `pos?`, `neg?`, `zero?`              Verificam sinal ou zero
  `number?`, `string?`                 Verificam tipo numérico ou string
  `map?`, `vector?`, `list?`, `set?`   Verificam tipo de coleção
  `nil?`, `some?`                      Verificam se é `nil` ou não é `nil`
  `inc`, `dec`                         Incrementam ou decrementam em 1
  `str`                                Converte/concatena valores em string
  `count`                              Retorna a quantidade de elementos
  `empty?`                             Verifica se uma coleção está vazia
  `get`                                Busca um valor em estrutura associativa ou indexada
  `assoc`                              Associa chave/posição a valor, retornando nova estrutura
  `update`                             Atualiza valor de uma chave aplicando uma função
  `conj`                               Adiciona elementos conforme a estrutura da coleção
  `vec`                                Converte uma coleção em vetor
  `seq`                                Obtém uma sequência de uma coleção, quando possível

## 13. Conceitos importantes

### Função versus chamada

`somar` é uma referência à função; `(somar 2 3)` é a chamada que a
executa.

### Predicado

Função usada para testar uma condição. Por convenção, nomes
frequentemente terminam em `?`, como `ativo?`.

### `nil` versus `false`

Ambos são falsy, mas são valores diferentes. `if-let` considera os dois
falsy; `if-some` considera apenas `nil` como ausência.

### Lazy sequence

Operações como `map` e `filter` podem produzir resultados sob demanda.
Nem todo processamento acontece necessariamente quando a sequência é
criada.

### Sequência versus vetor

Sequência é uma abstração para percorrer elementos; vetor é uma
estrutura concreta. Use `vec` ou `into []` quando precisar materializar
o resultado como vetor.

### Imutabilidade

`assoc`, `update`, `conj` e `dissoc` retornam novas estruturas; não
alteram a coleção original.

## 14. Índice rápido por intenção

  -----------------------------------------------------------------------
  Quero...                            Recurso
  ----------------------------------- -----------------------------------
  Definir uma função                  `defn`, `fn`

  Aceitar vários argumentos           `&`

  Passar coleção como argumentos      `apply`

  Extrair dados de mapas/vetores      Destructuring

  Nomear cálculos intermediários      `let`

  Escolher entre condições            `if`, `cond`, `when`

  Tratar valor possivelmente ausente  `if-let`, `when-let`, `if-some`,
                                      `when-some`

  Combinar condições                  `and`, `or`

  Criar função configurável           Closure

  Transformar elementos               `map`

  Selecionar/remover elementos        `filter`, `remove`

  Acumular resultado                  `reduce`

  Verificar existência/universalidade `some`, `every?`

  Pegar/descartar elementos           `take`, `drop`

  Processar até uma condição falhar   `take-while`, `drop-while`

  Ordenar                             `sort`, `sort-by`

  Combinar sequências                 `concat`

  Construir coleção de destino        `into`

  Combinar chaves e valores           `zipmap`

  Compor funções                      `comp`

  Fixar argumentos                    `partial`

  Inverter predicado                  `complement`

  Aplicar várias funções à mesma      `juxt`
  entrada                             

  Encadear transformações             `->`, `->>`
  -----------------------------------------------------------------------
