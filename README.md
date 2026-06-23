# Githubcopilot-Code-Review-Workflow

Sandbox template repository for testing **GitHub Copilot automatic code review** on pull requests.

This repo mirrors the language stack of the real services it will be rolled out to:

| Language   | Sample module path | Mirrors real repo                                 |
|------------|--------------------|---------------------------------------------------|
| Java       | `java-sample/`     | `mfc-gwam/eb-ssms-bonus-unit-service` etc.        |
| TypeScript | `ts-sample/`       | `ngtszch_manulife/service-portal-test-agent`      |

## How code review works on every PR

1. **Native Copilot code review** (configured at org level via ruleset) — inline comments on changed lines.
2. **Custom workflow `Copilot PR Impact Review`** — one summary comment with three sections:
   - **3a** Review of the original repo (base branch) — bug scan + suggestions
   - **3b** Review of the committed changes in this PR — errors / smells in the diff
   - **3c** Impact comparison between base and head — what may break

## How to test

1. Create a branch from `main`.
2. Edit anything in `java-sample/` or `ts-sample/`.
3. Open a PR against `main`.
4. Both reviewers should run within ~1 minute.