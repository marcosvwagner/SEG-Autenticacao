```mermaid
classDiagram
App --> UserService
App --> UserRepository

    UserService --o User
    UserService ..|> PasswordHashing

    UserRepository --> User

    BancoDados --|> UserRepository
    ArquivosTexto --|> UserRepository
    Memoria --|> UserRepository

    class App {
    }

    class User {
    }

    class UserService {
    }

    class UserRepository {
    }
    <<interface>> UserRepository

    class PasswordHashing {
    }

    class BancoDados {
    }

    class ArquivosTexto {
    }

    class Memoria {
    }
```
