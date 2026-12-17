PARASITA — A SEGUNDA CONSCIÊNCIA
Minecraft Java 1.20.1 | Forge 47.2.0 | Java 17

O QUE ESTA VERSÃO IMPLEMENTA
- Esporo Parasita: botão direito para infectar.
- Sussurros e partículas durante a noite.
- Impulsos de movimento em direção a criaturas próximas à noite (protótipo de controle).
- Sobreviva a 3 noites para desbloquear EQUILÍBRIO.
- No Equilíbrio, regeneração lenta quando a vida está abaixo de 50%.
- Garra Simbiótica: ataque em área.
- Foco de Tentáculos: desacelera criaturas próximas.
- Amuleto do Rugido: afasta criaturas próximas.

LIMITES DESTA VERSÃO
É uma primeira versão jogável do núcleo, não um mod final impecável.
O controle noturno ainda não bloqueia completamente teclado/câmera.
Os itens usam modelos vanilla provisórios.
Ainda faltam transformações visuais, animações, sons próprios, interface de resistência,
árvore de 15 poderes e os quatro finais com escolhas.

COMO COMPILAR NO WINDOWS
1. Instale JDK 17 x64: https://adoptium.net/temurin/releases/?version=17
   Durante a instalação, marque Add to PATH e JAVA_HOME.
2. Instale Gradle 8.1 ou superior: https://gradle.org/install/
3. Extraia o ZIP.
4. Abra a pasta extraída, clique na barra de endereço, digite cmd e Enter.
5. Confira: java -version
6. Execute: gradle build
7. O primeiro build precisa de internet para baixar ForgeGradle e dependências.
8. Se der certo, o JAR estará em build\libs\parasita-1.0.0.jar.
9. Copie o JAR para %appdata%\.minecraft\mods.
10. Inicie Minecraft 1.20.1 com Forge 47.2.0.

ITENS PARA TESTAR (comandos no chat)
 /give @p parasita:parasite_spore
 /give @p parasita:symbiote_claw
 /give @p parasita:tendril_focus
 /give @p parasita:roar_charm

Use o esporo primeiro e sobreviva a três noites. Depois teste os três itens de poder.
Se gradle build falhar, copie o erro inteiro do terminal.
