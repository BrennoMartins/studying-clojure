(ns advanced-topics.creating-and-extending-abstractions-multimethods-protocols-records.records)

;1. O que é um Record?
;Um Record é uma estrutura de dados que permite criar um tipo próprio, com campos previamente definidos.
;Imagine que estamos desenvolvendo nosso sistema financeiro e queremos representar um cliente.

;Poderíamos utilizar um mapa:
(def cliente
  {:nome "João"
   :email "joao@email.com"
   :idade 30})
;Funciona perfeitamente.
;Mas imagine que queremos criar um tipo específico chamado Cliente, que represente esse conceito em nossa aplicação.
;É para isso que existe defrecord.

;2. Criando nosso primeiro Record
(defrecord Cliente [nome email idade])
;Pronto! Criamos um novo tipo chamado Cliente, com três campos:
;- nome
;- email
;- idade
;Agora podemos criar instâncias:
(def cliente-1
  (->Cliente "João" "joao@email.com" 30))

;Observe a sintaxe ->Cliente.
;Ela é uma função construtora gerada automaticamente pelo defrecord.
;Também existe a função map->Cliente, que recebe um mapa:

(def cliente-2
  (map->Cliente
    {:nome "Maria"
     :email "maria@email.com"
     :idade 28}))
;As duas formas criam instâncias do tipo Cliente.

;3. Acessando os campos
;Uma característica interessante é que Records podem ser utilizados de maneira muito semelhante aos mapas.
;Podemos acessar seus campos com keywords:
(:nome cliente-1)
;;; "João"
;
(:email cliente-1)
;;; "joao@email.com"
;
(:idade cliente-1)
;;; 30

;Também podemos utilizar get:
(get cliente-1 :nome)
;;; "João"

;E até desestruturar:
(let [{:keys [nome idade]} cliente-1]
  (str nome " tem " idade " anos"))
;Resultado:
;João tem 30 anos

;4. Records são imutáveis?
;Sim! Assim como os mapas do Clojure, Records são imutáveis.
;Podemos utilizar assoc para alterar um campo:
;(def cliente-atualizado
;  (assoc cliente-1 :idade 31))
;Mas atenção: isso não modifica o objeto original.
;(:idade cliente-1)
;;; 30

;(:idade cliente-atualizado)
;;; 31

;Outra característica interessante: Records permitem associar chaves adicionais, além dos campos declarados.
(assoc cliente-1 :ativo true)
;O resultado continua sendo um Record, agora com uma entrada adicional.
;Isso não significa que :ativo passou a ser um campo declarado na definição do tipo.

;5. Record versus Map
;Essa é uma comparação importante:
;Característica	/ Map	/ Record
;Estrutura	/ Chaves e valores livres	/ Tipo com campos definidos
;Criação	/ {} ou hash-map	/ defrecord
;Acesso por keyword	/ Sim	/ Sim
;Imutabilidade	/ Sim	/ Sim
;Campos adicionais	/ Sim /	Sim
;Tipo próprio	/ Não	/ Sim
;Implementar Protocols	/ Não diretamente como tipo próprio	/ Sim

;A grande diferença é que um Record representa um tipo específico da aplicação.
;Por exemplo, podemos distinguir um cliente de um produto:
(defrecord Produto [nome preco])
(defrecord Cliente [nome email])

(def produto (->Produto "Arroz" 25.0))
(def cliente (->Cliente "João" "joao@email.com"))
;
(type produto)
;;; user.Produto
;
(type cliente)
;;; user.Cliente
;Embora ambos tenham campos semelhantes, são tipos diferentes.

;6. Records e Protocols: trabalhando juntos
;Agora vamos conectar com a aula anterior.
;Imagine que queremos definir uma operação descrever para diferentes entidades do sistema.

;Primeiro, declaramos o Protocol:
(defprotocol Descritivel
  (descrever [this]))

;Agora implementamos em nosso Record:
(defrecord Cliente [nome email]
  Descritivel
  (descrever [this]
    (str "Cliente: " nome " - " email)))

;E podemos utilizar:
(def cliente
  (->Cliente "João" "joao@email.com"))
;
(descrever cliente)
;; "Cliente: João - joao@email.com"

;Perceba a combinação:
;- defrecord cria nosso tipo.
;- defprotocol define um comportamento.
;- descrever é implementado pelo Record.
;É uma maneira muito interessante de organizar aplicações.

;7. Quando utilizar cada recurso?
;Vamos consolidar os três conceitos principais do capítulo:
;Multimethods
;Escolha de comportamento
;Você quer selecionar uma implementação com base em uma função de despacho, que pode considerar qualquer critério. ;
;Exemplo: calcular uma tributação diferente conforme o tipo de operação e a região.

;Protocols
;Contrato de comportamento
;Você quer definir operações que diferentes tipos devem implementar.
;Exemplo: diferentes formas de pagamento implementando processar.

;Records
;Tipos próprios
;Você quer representar entidades com campos definidos.
;Exemplo: Cliente, Produto, Venda e Conta.

;8. Um exemplo de arquitetura combinando os três
;Imagine nosso sistema de vendas:
(defrecord Produto [nome preco estoque])
(defrecord Servico [nome preco])

(defprotocol Precificavel
  (calcular-preco [this]))

(defrecord Produto [nome preco estoque]
  Precificavel
  (calcular-preco [this]
    preco))
;O exemplo acima é apenas ilustrativo da combinação de conceitos;
;em um projeto real, cada tipo deve ser definido uma única vez, reunindo seus campos e implementações.

;Podemos utilizar Records para representar nossos dados e Protocols para definir comportamentos comuns.
;Se precisarmos selecionar uma regra com base em critérios mais complexos, podemos utilizar Multimethods.

;Quero destacar três aprendizados:
;1. Multimethods: permitem despachar comportamentos com base em critérios personalizados.
;2. Protocols: definem contratos de comportamento para diferentes tipos.
;3. Records: permitem criar tipos próprios com campos definidos.