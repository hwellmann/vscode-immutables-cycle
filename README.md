# vscode-java / Immutables builder reproducer

## Environment

- vscode-java 1.59.0 (bundled Eclipse JDT Language Server 1.64.0)
- Eclipse Temurin JDK 25.0.5.1
- Immutables 2.12.3
- Maven 3.10.0 for the command-line comparison

## Reproduce

1. Start with a fresh copy of this folder, without `target/` or Eclipse project
   metadata. Do **not** run Maven first.
2. Open the folder in VS Code with vscode-java 1.59.0 and import the Maven
   project. Wait for project import and annotation processing to finish.
3. Open `src/main/java/repro/Sample.java` and inspect the Problems view.

The installed language server, tested using an isolated LSP client and a fresh
workspace, reported:

```
The type Builder cannot subclass the final class ImmutableSample.Builder<T>
```

It also reported a type-hierarchy cycle in the generated `ImmutableSample`.
The generated declaration was `public static final class Builder<T> extends
Sample.Builder<T>`.

## Command-line comparison

In a separate fresh copy of this folder, run `mvn clean compile` using JDK 25.
The build succeeds, and the generated `ImmutableSample.Builder` is non-final
and does not extend `Sample.Builder`.

Running Maven first can leave generated output that masks the language-server
diagnostic. If that happens, close the project and retry with a fresh copy and
a fresh Java language-server workspace.
