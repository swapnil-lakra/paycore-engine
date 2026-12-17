# paycore-engine

Extensible Core Java payment & wallet processing engine built with strict object-oriented design, immutable domain models, controlled state transitions, and custom runtime exception hierarchies.

## Overview

`paycore-engine` models core wallet and payment domain behavior using pure Core Java (JDK 25) and Maven. Rather than relying on mutable public fields or generic CRUD patterns, the codebase enforces invariants at construction and state-transition boundaries—laying a clean foundation for Spring Boot service layers, dependency injection, and automated testing in upcoming phases.

## Architecture Snapshot (Up to Phase 6)

```text
src/main/java/com/paycore/
├── domain/
│   ├── PaymentMode.java              # Supported payment rails (UPI, CARD, NET_BANKING)
│   ├── TransactionStatus.java        # Transaction outcome states (SUCCESS, FAILED, PENDING)
│   ├── AuditableEntity.java          # Abstract base with id & createdAt (super constructor chaining)
│   ├── WalletAccount.java            # Encapsulated balance with controlled deposit() / withdraw()
│   ├── PaymentRequest.java           # Immutable payment request DTO
│   ├── TransactionReceipt.java       # Immutable transaction receipt DTO
│   └── PaymentConstants.java         # Non-instantiable utility class with public static final constants
├── exception/
│   ├── PaymentException.java               # Base unchecked domain exception
│   ├── InsufficientBalanceException.java # Insufficient wallet funds exception
│   └── InvalidPaymentException.java      # Invalid payment state/input exception
├── repository/
│   ├── AccountRepository.java            # Account persistence contract
│   ├── TransactionRepository.java        # Transaction history persistence contract
│   ├── InMemoryAccountRepository.java    # Thread-safe in-memory account store
│   └── InMemoryTransactionRepository.java# Thread-safe in-memory transaction store
├── gateway/
│   ├── PaymentProcessor.java             # Gateway interface + Java 8 default supportsRefund()
│   ├── AbstractPaymentProcessor.java     # Final process() flow, validation, receipt builder & abstract hook
│   ├── UpiPaymentProcessor.java          # UPI gateway implementation
│   ├── CardPaymentProcessor.java         # Card gateway implementation (supportsRefund = true)
│   ├── NetBankingPaymentProcessor.java   # NetBanking gateway implementation
│   └── PaymentProcessorRegistry.java     # EnumMap-based runtime processor lookup
├── service/
│   └── PaymentService.java               # Orchestrates payment flow via Constructor DI
├── Main.java                             # Manual dependency graph wiring & CLI demo flow
└── ...

src/test/java/com/paycore/
└── PaymentServiceTest.java               # JUnit 5 tests for payment flow, exceptions & equality
```

## Key OOP & Design Decisions

- **Encapsulation & Invariant Protection:** `WalletAccount` keeps `balance` private without a public setter; mutations occur only through `deposit()` and `withdraw()` after validating amounts and available balance.

- **Immutability for Financial Payloads:** `PaymentRequest` and `TransactionReceipt` use `final` classes and `private final` fields so request/receipt data cannot be mutated mid-flow.

- **Equality Contract (`equals` & `hashCode`):** Domain identities (`accountId`, `requestId`, `transactionId`) drive consistent `equals()`, `hashCode()`, and `toString()` implementations for safe collection behavior.

- **Unchecked Domain Exceptions:** `PaymentException` extends `RuntimeException` so business failure cases (`InsufficientBalanceException`, `InvalidPaymentException`) propagate cleanly without polluting every method signature with checked `throws` clauses.

- **Non-Instantiable Constants:** `PaymentConstants` uses a `private` constructor and `final` class declaration with `public static final` values and zero mutable static state.

- **Template Method & Runtime Polymorphism:** `AbstractPaymentProcessor` keeps `process() final` to protect validation and receipt creation while delegating `executeGatewayPayment()` to mode-specific processors routed via `PaymentProcessorRegistry`.

- **Interface Contract vs. Default Capabilities:** `PaymentProcessor` defines core processing behavior and provides a `default boolean supportsRefund()` hook overridden only by gateways that support refunds (`CardPaymentProcessor`).

- **Constructor-Based Dependency Injection (DIP):** `PaymentService` receives `AccountRepository`, `TransactionRepository`, and `PaymentProcessorRegistry` via its constructor rather than instantiating concrete classes with `new`, keeping orchestration decoupled and testable.

- **Domain Orchestration & Atomic State Flow:** `PaymentService` validates account existence and sufficient balance before invoking the selected gateway processor, withdrawing funds, persisting updated state, and recording the immutable receipt.

## Build & Verification

Prerequisites: **Java 25** and **Apache Maven 3.9+**.

```bash
mvn test-compile

mvn test
java -cp target/classes com.paycore.Main
```

## Development Roadmap

- [x] **Phase 1:** Maven project setup (Java 25, JUnit 5), `.gitignore`, and package layout

- [x] **Phase 2:** Domain enums, `AuditableEntity`, `WalletAccount`, and immutable `PaymentRequest` / `TransactionReceipt`

- [x] **Phase 3:** Custom runtime exception hierarchy and `PaymentConstants`

- [x] **Phase 4:** Repository interfaces (`AccountRepository`, `TransactionRepository`) and in-memory implementations

- [x] **Phase 5:** Polymorphic payment processors (`PaymentProcessor`, `AbstractPaymentProcessor`, gateway implementations) and registry

- [x] **Phase 6:** `PaymentService` with constructor injection, JUnit 5 unit tests, and full architecture guide

## License

This project is licensed under the [MIT License](./LICENSE).


