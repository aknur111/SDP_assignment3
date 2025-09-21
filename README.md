# Adapter Pattern — Payment Integration

## Introduction
This project demonstrates the **Adapter** structural pattern on a payment domain.
Goal: integrate a legacy cash-only register with a modern unified `Payment` interface
without changing client code.

## Structure
- **Target (Payment)** – modern interface with `pay(double amount)`.
- **Adaptee (LegacyCashRegister)** – legacy class with `payCash(double amount)`.
- **Adapter (CashToCardAdapter)** – implements `Payment`, internally calls `payCash(...)`.
- **Concrete Implementation (CardPayment)** – modern payment implementation for cards.
- **Client (DemoAdapter/Main)** – uses only `Payment` and is unaware of the concrete class.

## How it works
- For card payments the client uses `CardPayment`.
- For cash payments the client uses `CashToCardAdapter`, which delegates to `LegacyCashRegister`.
- The client depends only on `Payment` → polymorphism + encapsulation.

## Clean Code
- **SRP:** each class has a single responsibility (adapter only adapts).
- **OCP:** add new payment types by new classes; client code unchanged.
- **Encapsulation:** client hides realization details behind `Payment`.
- **Consistency:** unified output format; clean `Main`.

## Run
- Entry point: `app.Main`.
- Expected output:
