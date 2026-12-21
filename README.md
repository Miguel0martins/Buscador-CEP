# Buscador de CEP

Aplicação de console em Java que consulta um CEP na API ViaCEP, mostra o endereço no terminal e salva o resultado em um arquivo JSON.

## Tecnologias
- Java 16 ou superior (usa `record`)
- `HttpClient` (java.net.http) para chamar a API
- Gson 2.10.1 para converter o JSON
- API ViaCEP

## Como funciona
1. O programa pede um CEP no console.
2. Consulta `https://viacep.com.br/ws/{cep}/json`.
3. Converte a resposta em um `record` `Endereco` (localidade, uf, região, bairro, logradouro).
4. Mostra o resultado no console e salva em um arquivo `.json`.

## Como rodar
1. Clone o repositório.
2. Adicione o `gson-2.10.1.jar` ao classpath do projeto.
3. Execute a classe `principal`.
4. Digite um CEP com 8 números, com ou sem hífen (ex.: `01310100` ou `01310-100`).
## Exemplo de uso
Entrada: `01310100`

Saída no console:
`Endereco[localidade=São Paulo, uf=SP, regiao=Sudeste, bairro=Bela Vista, logradouro=Avenida Paulista]`

O programa também gera um arquivo `SP.json` com os mesmos dados.

## Limitações conhecidas
- CEP inexistente retorna os campos como `null` e o tratamento ainda não foi implementado.
- O arquivo é nomeado com a UF (por exemplo `SP.json`), então uma nova consulta do mesmo estado sobrescreve a anterior.
- Comportamento com CEP digitado com hífen: <preencha depois de testar>.

## Próximos passos
- Tratar CEP inválido ou inexistente.
- Nomear o arquivo com o próprio CEP.