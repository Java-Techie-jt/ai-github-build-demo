# AI Investigates My Failed GitHub Build — JavaTechie Demo

## Goal
Demonstrate a **real GitHub Actions test failure** and Claude's use of GitHub MCP tools to inspect logs, identify the missing 10% checkout discount, create a fix branch and PR, and validate a green CI run.

**Designed to fail on purpose.** Do not fix source before the red-build recording.

## Requirements
- Java 21+ (works on Java 25 too), Maven 3.9+, Git
- A personal GitHub repository with Actions enabled
- Claude Desktop with **official GitHub MCP server** connected and Actions + repository + pull requests toolsets available.

## Run locally
```bash
java -version
mvn -version
mvn clean verify
```
Expected: **BUILD FAILURE** with two failing assertions:
- expected `<900.00>` but was `<1000.00>`
- expected `<2250.00>` but was `<2500.00>`

Expected 2 test failures and 2 passes. This verifies the test harness is detecting the intentional bug. Java console demo:
```bash
mvn -q -DskipTests package
java -cp target/classes com.javatechie.checkout.DemoApplication
```

## Publish the BROKEN revision to GitHub
1. Create a **new empty** GitHub repository called `ai-github-build-demo` (do not create README or license in GitHub UI).
2. In this directory:
```bash
git init -b main
git add .
git commit -m "Demo: checkout discount regression triggers failed CI"
git remote add origin https://github.com/YOUR_USERNAME/ai-github-build-demo.git
git push -u origin main
```
3. GitHub → Actions → **Java Checkout CI** → latest run. Wait for red failure.
4. Expand `Build and run checkout tests` → `Run Maven tests`; confirm the failing assertions.

## Claude demo prompts
1. `Use GitHub tools on YOUR_USERNAME/ai-github-build-demo. Find the latest failed Java Checkout CI run, retrieve failed job logs, and report only facts supported by the logs.`
2. `Inspect CheckoutService.java, CheckoutServiceTest.java and the failing job logs. Explain why a 10% discount test expected 900.00 but got 1000.00. Propose a minimal fix. Don't modify anything yet.`
3. `Create a branch fix/checkout-discount from main and change CheckoutService.calculatePayableAmount to subtract the computed discount. Leave the main branch untouched. Show the diff and wait for my approval before opening a PR.`
4. `Create a pull request from fix/checkout-discount to main describing the failing tests, root cause and code changes. Do not merge.`
5. `Inspect the PR's GitHub Actions checks and verify whether all tests pass. Report the real status; don't claim success while pending.`

## Expected minimal fix (instructor reference)
Replace:
```java
return orderAmount.setScale(2, RoundingMode.HALF_UP);
```
with:
```java
return orderAmount.subtract(discount).setScale(2, RoundingMode.HALF_UP);
```

## Validation checklist
- [ ] Local `mvn clean verify` FAILS before fix (expected)
- [ ] GitHub Actions on main is RED
- [ ] Claude retrieves actual run/log details rather than guessing
- [ ] Claude identifies missing discount subtraction
- [ ] PR changes only `CheckoutService.java` (ideally one line)
- [ ] CI is GREEN on PR after fix
- [ ] Original main CI run stays red (historical fact)
- [ ] Do NOT merge until reviewed and approved

## Troubleshooting
- If `mvn` unavailable: install Maven and check `mvn -version`.
- If workflow missing: confirm `.github/workflows/java-ci.yml` is committed and Actions enabled.
- If no Actions tools appear: enable the `actions` toolset in the official GitHub MCP configuration; verify access scopes.
- If AI cannot commit: it may only have read permissions. You can manually make the fix in a feature branch, push it and let Claude create/inspect the PR.
- If CI stays red: inspect the exact new run and make sure the fix branch contains the one-line subtraction change.
- Avoid exposing tokens during screen recording.

**No production application or real production logs are involved.** The error is a purposely created CI regression in a realistic checkout calculation.
