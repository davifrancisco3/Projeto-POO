Sistema de Gerenciamento de Reservas de Locais

Projeto desenvolvido para a disciplina de Programação Orientada a Objetos (POO), utilizando Java.

O sistema permite cadastrar locais destinados à realização de eventos e gerenciar suas reservas, aplicando conceitos de orientação a objetos, coleções, tratamento de exceções e persistência de dados.

Funcionalidades

- Cadastrar locais: registra novos espaços, informando código, nome, capacidade e tipo.
- Listar locais: exibe os espaços cadastrados.
- Realizar reservas: registra uma reserva vinculada a um local, com número, solicitante, data, horários e finalidade.
- Cancelar reservas: permite cancelar uma reserva pelo seu número de identificação.
- Consultar agenda: apresenta as reservas de um local específico.
- Calcular total de horas: informa a quantidade total de horas reservadas.
- Contar solicitantes diferentes: identifica a quantidade de solicitantes distintos.

Tipos de locais

O sistema trabalha com três tipos de locais:

- Pátio Coberto
- Anfiteatro
- Sala de Exposição

Cada tipo possui suas próprias regras, como duração máxima e horários de funcionamento.

Tecnologias utilizadas

- Java
- Java Collections Framework
- Arquivos CSV para persistência de dados
- Biblioteca padrão do Java

Conceitos de Programação Orientada a Objetos

O projeto utiliza diferentes conceitos estudados durante a disciplina:

- Encapsulamento: atributos privados ("private") e métodos de acesso ("getters").
- Herança: as classes específicas de locais herdam características da classe "LocalDeEvento".
- Abstração: "LocalDeEvento" funciona como uma classe abstrata, representando as características comuns dos locais.
- Polimorfismo: métodos sobrescritos permitem que cada tipo de local tenha suas próprias regras.
- Interfaces: utilização da interface "Exportavel" para padronizar a exportação de dados.
- Tratamento de exceções: exceções personalizadas ajudam a controlar erros e regras de negócio.

Estruturas de dados utilizadas

O projeto utiliza coleções do Java para organizar e manipular as informações:

Estrutura| Utilização
"ArrayList"| Armazenar as reservas.
"HashMap"| Indexar os locais por seus códigos de identificação.
"HashSet"| Identificar solicitantes diferentes, evitando duplicações.

Organização do projeto

O código está separado em pacotes de acordo com suas responsabilidades:

- "app": contém a classe principal "App", responsável pelo menu e pela interação com o usuário.
- "modelo": contém as classes que representam os locais, as reservas e a interface de exportação.
- "servico": contém a classe "GerenciadorReservas", responsável pelas operações e regras de gerenciamento.
- "excecao": contém as exceções utilizadas pelo sistema.
- "persistencia": contém a classe "ArquivoCSV", responsável pela leitura e gravação dos dados.

Persistência de dados

O sistema utiliza arquivos CSV para armazenar informações dos locais e das reservas.

Dessa maneira, os dados podem ser recuperados quando o programa é iniciado novamente, evitando que todas as informações sejam perdidas ao encerrar a execução.

Como executar

Requisitos

- JDK instalado e configurado no PATH do sistema.
- Java e compilador "javac" disponíveis no terminal.

Windows

1. Baixe ou clone o repositório.
2. Abra a pasta principal do projeto.
3. Abra o arquivo app.java
4. execute o comando: java -cp out br.edu.ifpe.reservas.app.App no terminal

O script realiza a compilação dos arquivos Java e inicia a classe principal "App".

Objetivo acadêmico

O objetivo do projeto é aplicar, na prática, os conceitos de Programação Orientada a Objetos utilizando Java, desenvolvendo um sistema organizado, funcional e capaz de gerenciar reservas de diferentes tipos de locais.

---
Autores: Davi Francisco de Lima Soares e Daniel Francisco da Silva Filho.
Disciplina: Programação Orientada a Objetos
Instituição: Instituto Federal de Pernambuco (IFPE)
