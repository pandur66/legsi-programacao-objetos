# 🚀 Preparação do Ambiente de Desenvolvimento Java

⚠️ **Atenção importante**: Instalem **sempre no disco local (C:)**.

👉 Nunca instalem no **OneDrive** — isso vai dar problemas!

---

## 1️⃣ Instalar o JDK (Java Development Kit)

- 🪟 **Windows** → [Descarrega aqui](https://corretto.aws/downloads/latest/amazon-corretto-21-x64-windows-jdk.msi)
- 🐧🍎 **Linux / macOS** → [Lista de downloads](https://docs.aws.amazon.com/corretto/latest/corretto-21-ug/downloads-list.html) → escolhe a versão certa para o teu sistema
- ▶️ Instala → “Next, Next, Finish”
- ✅ Confirma se está ok. Abre o terminal e executa os comandos:

  ```bash
  java -version
  javac -version
  ```

  👉 Se aparecerem as versões e forem iguais, já estás pronto. Se der erro ou se as versões forem diferentes → instala de novo para evitar chatices mais tarde.

---

## 2️⃣ Instalar o IDE NetBeans

- 🪟 **Windows** → [Descarrega aqui](https://github.com/Friends-of-Apache-NetBeans/netbeans-installers/releases/download/v27-build1/Apache-NetBeans-27.exe)
- 🐧🍎 **Linux / macOS** → [Lista de downloads](https://installers.friendsofapachenetbeans.org/) → escolhe a versão certa para o teu sistema
- ▶️ Instala → aceita termos → “Next, Next, Finish”.

---

## 3️⃣ Instalar o Notepad++

- 🪟 **Windows** → [Descarrega aqui](https://github.com/notepad-plus-plus/notepad-plus-plus/releases/download/v8.8.5/npp.8.8.5.Installer.x64.exe)
- 🐧🍎 **Linux / macOS** → [Lista de downloads](https://notepad-plus-plus.org/downloads/) → escolhe a versão certa para o teu sistema
- ▶️ Instala → aceita termos → “Next, Next, Finish”.

---

## 4️⃣ Primeiro programa “Olá Mundo”

1. Abre o **Notepad++**.
2. Copia este código:
   ```java
   public class OlaMundo {
       public static void main(String args[]) {
           System.out.println("Ola Mundo!");
       }
   }
   ```
3. 💾 Guarda o ficheiro como **OlaMundo.java**

   🚨😱 **Atenção**: Antes de guardar, confirma que o tipo escolhido é **Java source file (`.java`)**.

   👉 Se não fizeres isto, vai dar erro ao compilar!

4. No Notepad++ → Ficheiro → Abrir pasta de conteúdo → Cmd.
5. Compila (aqui tens de pôr a extensão `.java`):
   ```bash
    javac OlaMundo.java
   ```
6. Executa (🚨 atenção: aqui já não se coloca a extensão!):
   ```bash
   java OlaMundo
   ```
   🎉 Se aparecer Ola Mundo! → está pronto para começar a programar!

---

💡 Notas importantes

- Podes usar outros editores, IDEs ou versões de JDK se quiseres. Mas 👉 nas aulas só vais ter ajuda com o JDK Corretto 21, NetBeans 27 e Notepad++.
- No trabalho de grupo, combinem e usem todos a mesma versão do JDK e as mesmas ferramentas. Assim evitam erros chatos e discussões desnecessárias 😉.
