# MockGrokChat (mock AI chat server)

Minimal Spring Boot project implementing a small in-memory chat API for Users, Sessions, and Messages.

Run locally:

```powershell
cd D:\JavaToy\MockGrokChat
mvn spring-boot:run
```

Build jar:

```powershell
cd D:\JavaToy\MockGrokChat
mvn -DskipTests package
java -jar target\mockgrokchat-0.0.1-SNAPSHOT.jar
```

Git push (create repo on GitHub first or use remote):

```powershell
git remote add origin https://github.com/DDDSSSTTT/MockGrokChat.git
git push -u origin main
```

API endpoints: see controllers in `src/main/java`.
