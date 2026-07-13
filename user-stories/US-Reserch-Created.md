## CT1. Cadastro de usuário com e-mail inválido
Como gestor do sistema quero cadastrar usuários no sistema para possibilitar o acesso.

Critérios de aceitação
- DADO que o campo e-mail não contenha @ QUANDO o cadastro for submetido, ENTÃO o sistema deve bloquear a operação.
- DADO que o campo e-mail contenha caracteres especiais, QUANDO o cadastro for submetido, ENTÃO o sistema deve bloquear a operação.

## CT2. Cadastro de usuário com senha forte
Como segurança da informação quero validar a senha de cadastrada de um usuário para assegurar requisitos mínimos de segurança.

Critérios de aceitação
- DADO que a senha informada QUANDO não tiver no mínimo 8 caracteres ENTÃO o sistema deve retornar o erro "Deve conter no mínimo 8 caracteres".
- DADO que a senha informada QUANDO não tiver no mínimo 1 caracter maiúsculo ENTÃO o sistema deve retornar o erro "Deve conter letras em maiúsculo".
- DADO que a senha informada QUANDO não tiver no mínimo 1 caracter especial ENTÃO o sistema deve retornar o erro "Deve conter um caracter especial".

## CT3. Validação de confirmação de senha
Como segurança da informação quero validar a confirmação de senha de um usuário para assegurar que a senha e a confirmação sejam iguais.

Critérios de aceitação
- DADO que a senhas informadas QUANDO fprem diferentes ENTÃO o sistema deve retornar o erro "Senhas inválidas".


## CT4. Cadastro de produto 
Como administrador do sistema quero cadastrar produtos para controle de estoque.

Critérios de aceitação
- DADO que o nome do produto esteja vazio, QUANDO o cadastro for executado, ENTÃO o sistema deve impedir a gravação.
- DADO que o preço seja menor ou igual a zero, QUANDO o cadastro for submetido, ENTÃO o sistema deve exibir erro de validação.

## CT5. S/CA Consulta de registro por identificador
Como usuário do sistema, quero consultar os valores de um produto para realizar uma venda.

## CT6. Atualização de produto com dados válidos
Como administrador do sistema quero atualizar as quantidades dos produtos em estoque para controle de estoque.

## CT7. Atualização de usuário com e-mail duplicado
Como administrador do sistema quero vatualizar o email de um usuário para atualizar os dados.

Critérios de aceitação
- DADO que o e-mail já esteja vinculado a outro usuário, QUANDO a atualização for enviada, ENTÃO o sistema deve rejeitar a alteração.
- DADO que o e-mail contenha @ QUANDO a atualização for enviada, ENTÃO o sistema deve aceitar a modificação.

## CT8. Exclusão de usuário existente
Como administrador do sistema quero realizar a exclusão de usuário, para remover do sistema.

Critérios de aceitação
- DADO que o usuário exista, QUANDO a exclusão for solicitada, ENTÃO o sistema deve remover o registro.
- DADO que o usuário seja removido, QUANDO a listagem for consultada, ENTÃO o registro não deve mais aparecer.
- DADO que o identificador não exista, QUANDO a exclusão for solicitada, ENTÃO o sistema deve retornar erro.
