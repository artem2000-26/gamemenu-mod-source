Как собрать мод «Game Menu» (/game в чате):

1. Скачай MDK для NeoForge 1.21.1 (neoforged.net или GitHub NeoForgedMDK, ветка 1.21.1).
2. Распакуй его. Удали папку src/main/java/com/example/examplemod/.
3. Скопируй сюда из этого архива папку src/ и файл gradle.properties
   (заменив файл gradle.properties из MDK).
4. В build.gradle в блоке mods { } замени examplemod на gamemenu.
5. В терминале в папке проекта выполни: ./gradlew build (Windows: gradlew.bat build).
6. Готовый мод: build/libs/gamemenu-1.0.0.jar. Положи его в папку mods
   профиля NeoForge 1.21.1.

Нужна JDK 21. Для проверки можно выполнить ./gradlew runClient.
