# Workspace

## Overview

pnpm workspace monorepo using TypeScript. Each package manages its own dependencies.

## Stack

- **Monorepo tool**: pnpm workspaces
- **Node.js version**: 24
- **Package manager**: pnpm
- **TypeScript version**: 5.9
- **API framework**: Express 5
- **Database**: PostgreSQL + Drizzle ORM
- **Validation**: Zod (`zod/v4`), `drizzle-zod`
- **API codegen**: Orval (from OpenAPI spec)
- **Build**: esbuild (CJS bundle)

## Key Commands

- `pnpm run typecheck` — full typecheck across all packages
- `pnpm run build` — typecheck + build all packages
- `pnpm --filter @workspace/api-spec run codegen` — regenerate API hooks and Zod schemas from OpenAPI spec
- `pnpm --filter @workspace/db run push` — push DB schema changes (dev only)
- `pnpm --filter @workspace/api-server run dev` — run API server locally

See the `pnpm-workspace` skill for workspace structure, TypeScript setup, and package details.

## Java Employee Management System

Located in `EmployeeManagementSystem/`.

### Structure
- `src/Employee.java` — Employee entity class (encapsulation, getters/setters)
- `src/EmployeeManager.java` — Business logic layer (ArrayList storage, CRUD operations)
- `src/Main.java` — Menu-driven console UI (entry point)
- `compile_and_run.sh` — Shell script to compile and run the application

### How to Run
```bash
cd EmployeeManagementSystem
bash compile_and_run.sh
```
Or manually:
```bash
javac -d out src/Employee.java src/EmployeeManager.java src/Main.java
java -cp out Main
```

### Runtime
Java: GraalVM 22.3.1 (installed via Replit modules)
