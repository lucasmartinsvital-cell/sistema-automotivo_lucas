INSERT INTO tbl_marcas (id, ativo, data_cadastro, nome, pais_origem) VALUES (1, true, CURRENT_TIMESTAMP, 'Toyota', 'Japao');
INSERT INTO tbl_marcas (id, ativo, data_cadastro, nome, pais_origem) VALUES (2, true, CURRENT_TIMESTAMP, 'Honda', 'Japao');
INSERT INTO tbl_marcas (id, ativo, data_cadastro, nome, pais_origem) VALUES (3, true, CURRENT_TIMESTAMP, 'Ford', 'EUA');
INSERT INTO tbl_modelos (id, ativo, data_cadastro, nome, tipo_veiculo, id_marca) VALUES (1, true, CURRENT_TIMESTAMP, 'Corolla', 'CARRO', 1);
INSERT INTO tbl_modelos (id, ativo, data_cadastro, nome, tipo_veiculo, id_marca) VALUES (2, true, CURRENT_TIMESTAMP, 'Civic', 'CARRO', 2);
INSERT INTO tbl_veiculos (id, ativo, data_cadastro, ano_fabricacao, cor, observacoes, preco, quilometragem, status, id_modelo) VALUES (1, true, CURRENT_TIMESTAMP, 2020, 'Prata', 'Veiculo em bom estado', 85000.00, 42000, 'DISPONIVEL', 1);
