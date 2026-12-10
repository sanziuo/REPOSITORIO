
CREATE USER 'novo_usuario'@'localhost' IDENTIFIED BY 'SuaSenhaSegura123!';


GRANT SELECT, INSERT ON meu_banco.* TO 'novo_usuario'@'localhost';
GRANT ALL PRIVILEGES ON meu_banco.* TO 'usuario1'@'localhost';


REVOKE SELECT ON alunos FROM professor;



SHOW GRANTS FOR 'novo_usuario'@'localhost';        -- ver permissões
SELECT user, host FROM mysql.user;                 -- listar usuários
ALTER USER 'novo_usuario'@'localhost' IDENTIFIED BY 'NovaSenha!';  -- trocar senha
DROP USER 'novo_usuario'@'localhost';              -- excluir usuário