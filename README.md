# Java DDD Pragmatic Example

Este projeto é um exemplo simples de aplicação utilizando **Spring Boot** com uma abordagem de **DDD pragmático**.

A proposta é aplicar conceitos de DDD de forma simples e prática, sem seguir o modelo de forma rigorosa.

O CRUD base foi proposto em um mini-projeto do curso **Spring Boot Expert (Udemy)** da Udemy, 
porém a estrutura utilizando **DDD pragmático** foi uma adaptação minha para fins de estudo.

## 🧱 Estrutura

O projeto é organizado por feature (`Produto`), com separação em camadas:

* **presentation** → controllers e DTOs (entrada HTTP)
* **application** → serviços (orquestração dos casos de uso)
* **domain** → entidades e regras de negócio
* **infrastructure** → repositórios (persistência)

## 🧠 Decisões de design

* Uso de **DTOs** para desacoplar a API do domínio
* Regras de negócio concentradas na **entidade (domain)**
* **Service** responsável apenas por orquestrar o fluxo
* Uso de **BigDecimal** para valores monetários
* Estrutura baseada em **DDD pragmático**, sem overengineering

## 🚀 Funcionalidades

* Criação de produto
* Listagem de produtos
* Atualização de produtos
* Deleção de produtos

## 📬 Exemplos de requisição

### Criar produto

POST /produtos

```json
{
  "nome": "Produto A",
  "descricao": "Exemplo",
  "preco": 100.00
}
```

## 📌 Objetivo

Projeto de estudo com foco em melhorar organização de código, separação de responsabilidades e aplicação prática de conceitos de arquitetura.

---
