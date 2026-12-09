CREATE TABLE IF NOT EXISTS usuario (
 id SERIAL PRIMARY KEY, nome VARCHAR(120) NOT NULL, email VARCHAR(150) UNIQUE NOT NULL,
 senha VARCHAR(120) NOT NULL, ativo BOOLEAN NOT NULL DEFAULT TRUE
);
CREATE TABLE IF NOT EXISTS produto (
 id SERIAL PRIMARY KEY, nome VARCHAR(150) NOT NULL, descricao TEXT,
 preco NUMERIC(10,2) NOT NULL CHECK (preco >= 0), ativo BOOLEAN NOT NULL DEFAULT TRUE
);
CREATE TABLE IF NOT EXISTS pedido (
 id SERIAL PRIMARY KEY, usuario_id INTEGER NOT NULL REFERENCES usuario(id),
 data_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP, total NUMERIC(10,2) NOT NULL
);
CREATE TABLE IF NOT EXISTS pedido_item (
 id SERIAL PRIMARY KEY, pedido_id INTEGER NOT NULL REFERENCES pedido(id),
 produto_id INTEGER NOT NULL REFERENCES produto(id), quantidade INTEGER NOT NULL,
 preco_unitario NUMERIC(10,2) NOT NULL
);
INSERT INTO usuario(nome,email,senha,ativo) VALUES
 ('Administrador','admin@loja.com','admin123',TRUE)
ON CONFLICT(email) DO NOTHING;
INSERT INTO produto(nome,descricao,preco,ativo) VALUES
 ('Mouse','Mouse óptico USB',80.00,TRUE),
 ('Teclado','Teclado USB',120.00,TRUE),
 ('Monitor','Monitor LED 24 polegadas',750.00,TRUE),
 ('Headset','Fone com microfone',150.00,TRUE)
ON CONFLICT DO NOTHING;
