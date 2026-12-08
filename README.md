.github/workflows/build.yml
name: Crea Gioco Nokia
on: [push]
jobs:
  build:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4
      - uses: actions/setup-java@v4
        with:
          distribution: 'temurin'
          java-version: '8'
      - name: Scarica libreria Nokia e Compila
        run: |
          wget -q https://github.com
          javac -source 1.3 -target 1.3 -bootclasspath midpapi20.jar Pistola.java
          printf "Manifest-Version: 1.0\nMIDlet-Name: Pistola\nMIDlet-Version: 1.0\nMIDlet-Vendor: Io\nMIDlet-1: Pistola, , Pistola\nMicroEdition-Profile: MIDP-2.0\nMicroEdition-Configuration: CLDC-1.1\n" > MANIFEST.MF
          jar cfm Pistola.jar MANIFEST.MF Pistola*.class
      - name: Prepara Download
        uses: actions/upload-artifact@v4
        with:
          name: Gioco-Nokia-7230
          path: Pistola.jar
