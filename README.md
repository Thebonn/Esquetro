# Esquetro
<img width="1359" height="767" alt="image" src="https://github.com/user-attachments/assets/ca5bae82-d419-4d32-ab0a-b386a920253a" />

<br><br>
Esse é um programa simples em java que faz um esqueleto correr na sua tela aleatoriamente.<br>
> [!WARNING]
> Fiz apenas para mandar para amigos, então **não são esperadas atualizações futuras.**

<br>
Esse programa não tem acesso à internet, mas caso múltiplas pessoas estiverem com o programa rodando, elas vão ver o mesmo esqueleto passar na tela no mesmo segundo. <br>

<img width="365" height="222" alt="image" src="https://github.com/user-attachments/assets/c6a8b4f8-af84-434f-8fa7-2286f3ef25b1"/> <br><br>
Configure e teste o Esquetro no seus ícones de bandeja:
- Modo chroma key (retângulo verde grande que tampa grande parte da tela quando ele aparece)
- Taxa de aparição: O quão frequente ele vai aparecer para você
- Velocidade do passo da animação: Tempo que cada frame da animação vai ter, quanto menos, mais rápido

# Compatibilidade

## Linux

Esquetro foi criado e testado no Fedora KDE, apesar de alguns bugs de transparência de janela e falta de compatibilidade do Swing, consegui fazer funcionar, apesar de ser mais feinho. Não foi testado em outras distros ou ambientes de desktop.

## Windows

Foi testado no Windows 11 e funciona perfeitamente.

# Bibliotecas

Esquetro usa 2 bibliotecas para funcionar:
- [Flatlaf 3.7](https://www.formdev.com/flatlaf/) (LAF)
- [SystemTray 4.4](https://mvnrepository.com/artifact/com.dorkbox/SystemTray/4.4) (Biblioteca para o sistem tray funcionar no linux)
