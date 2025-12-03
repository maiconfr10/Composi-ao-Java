📌 Projeto — Sistema de Composição (Worker, Department, Contracts)

Um projeto simples em Java que demonstra composição de objetos, enumerações, manipulação de datas, e processamento de contratos de trabalho.

📖 Descrição do Projeto

Este projeto simula o cálculo de rendimento mensal de um trabalhador com base:

no salário base;

nos contratos por hora realizados durante um determinado mês;

no departamento ao qual o trabalhador pertence;

e no nível profissional (JUNIOR, MID_LEVEL, SENIOR).

O objetivo do projeto é demonstrar composição de classes, relacionamento 1-para-1 (Worker → Department) e 1-para-muitos (Worker → Contracts), além do uso de enum, SimpleDateFormat, Calendar, e boas práticas de organização de código em Java.

🧩 Conceitos de POO aplicados
✔️ Composição

Um Worker possui um Department → Relação 1:1

Um Worker possui vários HourContract → Relação 1:N

✔️ Enumeração

A classe possui o enum WorkerLevel, com os níveis:

JUNIOR

MID_LEVEL

SENIOR

✔️ Encapsulamento

Atributos privados

Getters e setters

Métodos especializados (addContract, removerContract, income)

✔️ Manipulação de datas

Formatação com SimpleDateFormat

Extração de mês/ano com Calendar

🛠️ Tecnologias utilizadas

Java 8+

SimpleDateFormat

Calendar

Padrão de composição (OO)

Scanner para entrada de dados

📂 Estrutura do Projeto
src/
 ├─ application/
 │   └─ Programa.java
 ├─ entities/
 │   ├─ Worker.java
 │   ├─ Departament.java
 │   ├─ HourContract.java
 │   └─ enums/
 │       └─ WorkerLevel.java

🚀 Como funciona
1. O usuário informa:

Nome do departamento

Dados do trabalhador

Salário base

Nível (JUNIOR, MID_LEVEL ou SENIOR)

2. Depois adiciona contratos:

Cada contrato contém:

Data (DD/MM/YYYY)

Valor por hora

Duração em horas

3. Por fim, o usuário informa um mês e ano (MM/YYYY).

O sistema calcula o rendimento mensal somando:

salário base + total dos contratos daquele mês

📌 Principais Métodos
🧮 income(int year, int month)

Calcula o rendimento do trabalhador no período solicitado.

➕ addContract(HourContract c)

Adiciona um contrato à lista.

➖ removerContract(HourContract c)

Remove um contrato da lista.

💻 Exemplo de Execução
Entre com o nome do departamento:
Design

Digite os dados do trabalhador 
Nome: Maria Silva
Level: MID_LEVEL
Base salarial: 3000
Quantos contratos esse trabalhador tem?
2

Entre com o 1 dado:
Date (DD/MM/YYYY): 
20/08/2023
Valor por hora:
50
Duração(horas):
20

Entre com o 2 dado:
Date (DD/MM/YYYY):
13/08/2023
Valor por hora:
70
Duração(horas):
10

Entre com o mes e o ano para calcula o rendimento (MM/YYYY): 08/2023

Name: Maria Silva
Departament: Design
Income for 08/2023: 4500.00

📘 Aprendizados do Projeto

Composição é uma técnica poderosa e muito usada na modelagem OO.

Classes podem conter outras classes como atributos.

Uma entidade pode ter vários relacionamentos.

Como manipular datas usando SimpleDateFormat e Calendar.

Como usar enums para níveis hierárquicos.

📄 Licença

Este projeto é apenas para fins de estudo e demonstração.
Sinta-se livre para usar, modificar ou melhorar!
