```mermaid
classDiagram

    App --> UserService
    App --> UserRepository
    App --> PasswordHash

    UserService --> User
    UserService --> UserRepository
    UserService --> PasswordHash

    class User {
        
    }

    class UserService {
    }

    class UserRepository {
    }
    <<interface>> UserRepository

    class PasswordHash {
    }
    <<abstract>> PasswordHash

    class BCryptHasher {
    }
    BCryptHasher --|> PasswordHash

    class PBKDF2Hasher {
    }
    PBKDF2Hasher --|> PasswordHash

    class SHA256Hasher {
    }
    SHA256Hasher --|> PasswordHash

    class PlainTextMemory {
    }
    PlainTextMemory ..|> UserRepository

    class InMemoryUserRepository {
    }
    InMemoryUserRepository ..|> UserRepository

```
