Atue como um Desenvolvedor Android Especialista em Jetpack Compose e Material Design 3.

Crie um aplicativo de Calculadora funcional.
Gere o código completo em um único arquivo (se possível) ou separe em 'CalculatorState', 'CalculatorViewModel' e 'CalculatorScreen'.

Requisitos de UI (Interface):
1. Use o Material Theme 3 com cores escuras (Dark Mode).
2. O display deve ocupar a parte superior (peso 1) mostrando a conta em andamento (texto menor) e o resultado atual (texto grande e em negrito).
3. O teclado deve ser um Grid de 4 colunas na parte inferior (peso 2).
4. Os botões de operação (+, -, /, *) devem ter uma cor de destaque (Laranja ou Roxo) diferente dos botões numéricos.
5. Botão 'AC' (All Clear) para limpar tudo e 'DEL' para apagar o último dígito.

Requisitos de Lógica (ViewModel):
1. Gerencie o estado usando `ViewModel` e `StateFlow` ou `MutableState`.
2. A lógica deve tratar números decimais (Double) mas exibir como Inteiro se não houver casa decimal (ex: mostrar "5" e não "5.0").
3. Impeça o crash do aplicativo se o usuário tentar dividir por zero (exiba "Erro").
4. Permita operações encadeadas (ex: 5 + 5 + 2 = 12).

Por favor, forneça o código da MainActivity.kt e as dependências necessárias.# calc
