# Serviço de Integração com a DataPrev

## O que é este projeto?

Este é um serviço de integração com a API da DataPrev que aplica os padrões da PDPJ, que aplica 
as boas práticas e padrões para o desenvolvimento de serviços para a PDPJ.

Este projeto aplica o padrão MVC tradicional, utiliza as dependências pdpj-commons 
e pdpj-starter. O mecanismo de comunicação com o message broker foi desenvolvido utilizando 
aspectos.
 

## Como executar este projeto?

Este projeto foi construído com Spring Boot e pode ser executado através do comando:

```bash
mvn spring-boot:run
```

## Como executar um container do projeto?

O primeiro passo é compilar o .jar da aplicação:

```bash
mvn clean package
```

Este projeto contém um dockerfile que pode ser construído com o seguinte comando

```bash
sudo docker build -t previdenciario:local .
```

Para executar o container execute o seguinte comando:

```bash
sudo docker run -it -d -p 8880:8880 t previdenciario:local
```

O serviço estará disponível em [http://localhost:8880](http://localhost:8880).


## PDPJ - Serviços Implementados DataPrev


# Dossie Medico Controller(post)

Cria um Registro do Pedido de Dossiê Médico. Caso a pessoa já possua um pedido, será registro o novo pedido e retornado os dados de todos os pedido existentes.

```
[
  {
    "cpf": "12345678901",
    "urlCallBack": "topico_msg_rabbitmq_listen"
  }
]
```

# Ordem Judicial Controller(post)

Cria um Registro de Ordem Judicial.

```
{
  "origem": "string",
  "servico": "JUDBAPD",
  "processo": {
    "abrangencia": {
      "codigoForum": 0,
      "nomeForum": "string",
      "numeroVara": 0,
      "orgaoJulgador": "string"
    },
    "instancia": 0,
    "numero": "string",
    "ordem": 0,
    "representanteLegal": {
      "cpf": "string",
      "dataInicioRepresentacao": "2021-07-23T15:21:28.810Z",
      "nome": "string",
      "tipo": "TUTOR",
      "tipoRepresentacao": "REPRESENTANTE_LEGAL"
    },
    "sentenca": {
      "acordo": true,
      "dataFinalPrazo": "2021-07-23T15:21:28.810Z",
      "dataInicioPrazo": "2021-07-23T15:21:28.810Z",
      "transitadoEmJulgado": true
    },
    "titular": {
      "cep": "string",
      "codigoIbgeMunicipio": 0,
      "cpf": "string",
      "endereco": "string",
      "municipio": "string",
      "nome": "string"
    }
  },
  "beneficio": {
    "dataCessacao": "2021-07-23T15:21:28.810Z",
    "dataInicio": "2021-07-23T15:21:28.810Z",
    "dataInicioIncapacidade": "2021-07-23T15:21:28.810Z",
    "dataInicioPagamento": "2021-07-23T15:21:28.810Z",
    "especie": 0,
    "implantacaoPadrao": "SIM",
    "nb": "string",
    "rendaMensalInicial": 0,
    "seguradoEspecial": true
  }
}
```