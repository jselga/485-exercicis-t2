# 485 - Programació Tema2 - Disseny modular

En aquest repositori trobaràs els exemples i exercicis del **tema 2 de 485 Programació**, dedicat als **mètodes i a la programació modular**. S’hi aniran afegint més materials a mesura que avancem en el tema.

## Projectes i fitxers

El material actual està organitzat en dos projectes de **NetBeans**:

| Projecte | Contingut | Fitxers Java al web |
|---|---|---|
| [`ExemplesMetodes`](ExemplesMetodes/) | Exemples de mètodes | [Consultar els fitxers `.java` de `src`](https://github.com/jselga/485-exercicis-t2/tree/main/ExemplesMetodes/src) |
| [`Metodes1`](Metodes1/) | Exercicis de mètodes | [Consultar els fitxers `.java` de `src`](https://github.com/jselga/485-exercicis-t2/tree/main/Metodes1/src) |

Pots obrir cada carpeta com un projecte de NetBeans o, si només vols consultar el codi, obrir els enllaços web de la taula i entrar a les carpetes i fitxers Java. Els projectes també es poden obrir a NetBeans des de la carpeta descarregada: selecciona **Obre projecte** i tria la carpeta `ExemplesMetodes` o `Metodes1`.

## Abans de començar

Aquest repositori és el material original de l’assignatura. Per evitar conflictes i poder rebre les actualitzacions correctament, segueix aquesta norma:

> **La carpeta que descarreguis o clonis és només per consultar el material. No hi editis, creïs, esborris ni canviïs de lloc cap fitxer.**

Fes els exercicis en una **altra carpeta**, separada d’aquesta. Si necessites partir d’un fitxer d’exemple, copia’l a la carpeta on treballaràs i edita’n la còpia. Així, quan actualitzis el repositori, les teves solucions no es barrejaran amb els fitxers originals.

## Opció recomanada: clonar amb Git

Clonar vol dir descarregar una còpia del repositori al teu ordinador. Després podràs obtenir les novetats amb una ordre senzilla.

### 1. Instal·la Git

Obre el **Terminal** d’Ubuntu i executa aquesta ordre per instal·lar Git:

```bash
sudo apt-get install git
```

Quan se’t demani, introdueix la contrasenya de l’ordinador i confirma la instal·lació si cal. Si Git ja està instal·lat, pots continuar amb el pas següent.

### 2. Tria on desar el repositori

Decideix en quina ubicació del teu ordinador vols desar el material, per exemple `Documents/485`. **No triïs una carpeta on ja tinguis un altre projecte o els teus exercicis.** Git crearà una carpeta anomenada `485-exercicis-t2`.

### 3. Obre un terminal a la ubicació triada

Obre l’aplicació **Terminal** d’Ubuntu i ves a la ubicació triada. Per exemple, si vols desar el repositori a Documents, escriu:

```bash
cd ~/Documents
```

Si vols desar-lo en un altre lloc, substitueix `~/Documents` pel camí d’aquesta ubicació. A `cd`, `~` representa la teva carpeta personal.

### 4. Clona el repositori

Copia aquesta ordre sencera al terminal i prem Retorn/Enter:

```bash
git clone https://github.com/jselga/485-exercicis-t2.git
```

Es crearà la carpeta `485-exercicis-t2` amb els fitxers del tema. Espera que acabi l’ordre abans de tancar el terminal.

### 5. Obre i consulta els exercicis

Obre la carpeta `485-exercicis-t2` amb l’explorador de fitxers o amb l’entorn de programació que facis servir. **No treballis directament dins d’aquesta carpeta.** Crea una altra carpeta per a les teves solucions i copia-hi els fitxers que necessitis.

## Com obtenir les actualitzacions

Quan el professorat indiqui que hi ha material nou o corregit:

1. Assegura’t que no tens cap fitxer obert des de la carpeta `485-exercicis-t2`.
2. Obre el **Terminal** d’Ubuntu.
3. Entra a la carpeta del repositori. Si l’has clonat dins de Documents, escriu:

   ```bash
   cd ~/Documents/485-exercicis-t2
   ```

   Si el vas desar en un altre lloc, adapta el camí. També pots escriure `cd ` (amb un espai al final) i arrossegar la carpeta `485-exercicis-t2` a la finestra del terminal; després prem Enter.

4. Descarrega les actualitzacions amb:

   ```bash
   git pull
   ```

5. Espera que acabi. Si no apareixen errors, torna a obrir els fitxers: ja tindràs la versió més recent.

**Recorda:** `git pull` funciona correctament si no has modificat els fitxers del repositori. Per això, guarda sempre els teus exercicis en una carpeta diferent. Si Git mostra un missatge d’error, no esborris ni sobreescriguis fitxers: conserva el missatge i demana ajuda al professorat.

## Alternativa sense instal·lar Git: descarregar un ZIP

També pots descarregar el material com un fitxer comprimit:

1. Obre [el repositori a GitHub](https://github.com/jselga/485-exercicis-t2).
2. Prem el botó verd **Code**.
3. Tria **Download ZIP**.
4. Quan s’acabi la descàrrega, obre el fitxer ZIP i extreu-ne el contingut en una ubicació que recordis. Es crearà una carpeta amb els fitxers.
5. Consulta el material des d’aquesta carpeta, però fes els exercicis en una altra.

Per obtenir les actualitzacions amb aquesta opció, torna a descarregar el ZIP i extreu-lo en una **carpeta nova**. No l’extreguis a sobre de la carpeta anterior. Així podràs comparar o consultar la versió antiga si et cal.

## Si tens cap problema

Comprova primer que ets dins de la carpeta correcta al terminal i que has escrit l’ordre tal com apareix en aquestes instruccions. Si encara no funciona, copia el missatge d’error o fes-ne una captura i consulta el professorat.
