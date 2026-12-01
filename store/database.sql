-- 1) Criar o banco 
CREATE DATABASE baozi_store;

-- 2) Rodar a aplicação uma vez, para as tabelas serem criadas

-- 3) Criar as chaves estrangeiras
USE baozi_store;

ALTER TABLE orders
  ADD CONSTRAINT fk_orders_customer FOREIGN KEY (cliente_id) REFERENCES customers (id),
  ADD CONSTRAINT fk_orders_product FOREIGN KEY (produto_id) REFERENCES products (id);