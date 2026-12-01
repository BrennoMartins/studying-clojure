(ns advanced-topics.working-with-jvm.files-input-output
  (:import (java.io File)))

;1. O que significa Input/Output?
;I/O significa Input/Output (Entrada e Saída).
;É a comunicação entre nosso programa e o ambiente externo.

;Alguns exemplos:
;- Input: ler um arquivo, receber dados de um usuário ou consumir informações de outro sistema.
;- Output: escrever em um arquivo, imprimir no terminal ou enviar dados para outro sistema.
;No Clojure, podemos fazer isso utilizando funções próprias da linguagem e classes Java.

;2. Lendo um arquivo
;Imagine que temos um arquivo chamado clientes.txt:
;João
;Maria
;Pedro

;Podemos utilizar slurp:
;(slurp "clientes.txt")

;Resultado:
;"João\nMaria\nPedro\n"
;O slurp lê o conteúdo inteiro do arquivo e retorna uma String.
;É uma maneira bastante simples de ler arquivos pequenos.

;Podemos transformar o conteúdo em uma coleção:
;(def clientes
;  (clojure.string/split-lines
;    (slurp "clientes.txt")))

;Resultado:
;["João" "Maria" "Pedro"]

;3. Escrevendo em um arquivo
;Para escrever, temos a função spit.
;(spit "clientes.txt" "João\nMaria\nPedro")

;Isso grava o conteúdo no arquivo.
;Atenção: por padrão, spit substitui o conteúdo existente.

;Se quisermos acrescentar informações sem apagar o conteúdo anterior:
;(spit "clientes.txt" "\nAna" :append true)
;Agora o arquivo também terá Ana.

;4. Utilizando Java Interop
;Lembra da classe java.io.File que vimos anteriormente?
;Podemos utilizá-la para representar e consultar arquivos e diretórios.
;(import java.io.File)
;
;(def arquivo (File. "clientes.txt"))
;Agora podemos chamar métodos Java:
;(.exists arquivo)
;;; true ou false

;(.getName arquivo)
;;; "clientes.txt"

;(.isFile arquivo)
;;; true ou false

;(.length arquivo)
;;; tamanho em bytes

;Perceba que File representa o arquivo no sistema de arquivos. Ela não lê automaticamente seu conteúdo.
;Para ler o conteúdo, podemos continuar utilizando slurp.

;5. Trabalhando com caminhos
;Também podemos trabalhar com diretórios:
(def diretorio (File. "dados"))
;
(.exists diretorio)
(.isDirectory diretorio)
(.mkdir diretorio)
;O método mkdir tenta criar o diretório.

;Para criar diretórios intermediários que ainda não existem, podemos usar:
;(.mkdirs (File. "dados/clientes/2026"))

;6. Um exemplo prático: relatório de vendas
;Imagine que queremos gerar um relatório simples:
;(def vendas
;  [{:produto "Arroz" :valor 25.0}
;   {:produto "Feijão" :valor 8.0}
;   {:produto "Óleo" :valor 7.5}])
;
;
;Calculamos o total:
;(def total
;  (reduce + (map :valor vendas)))
;
;
;Geramos o conteúdo:
;(def relatorio
;  (str "Relatório de vendas\n"
;       "Quantidade: " (count vendas) "\n"
;       "Total: R$ " total))
;
;
;E gravamos:
;(spit "relatorio.txt" relatorio)
;Pronto! Criamos um arquivo com o relatório.

;7. Cuidados importantes
;Existem algumas diferenças entre trabalhar com arquivos pequenos e arquivos grandes.

;Função	Comportamento
;slurp	/ Lê todo o conteúdo para memória
;spit	/ Escreve conteúdo em um arquivo
;File	/ Representa arquivos e diretórios
;io/reader	/ Cria um leitor de conteúdo
;io/writer	/ Cria um escritor de conteúdo

;Para arquivos grandes, é melhor trabalhar com leitura em fluxo (streaming), em vez de carregar tudo na memória.
;Também precisamos fechar recursos corretamente. Para isso, existe with-open, que veremos como parte importante desse assunto.
