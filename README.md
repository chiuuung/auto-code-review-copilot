# Githubcopilot-Code-Review-Workflow

Sandbox template repository for testing **GitHub Copilot automatic code review on pull requests**.

This repo mirrors the language stack of the real services it will later be rolled out to.

## Repository purpose

This repository is used to validate a **dual-review approach** on every Pull Request:

1. **Official GitHub Copilot code review**
2. **Custom GitHub Actions workflow: Copilot PR Impact Review**

The goal is to make sure these two review methods **work together** without duplicating each other.

---

## Sample language modules

| Language | Sample module path | Mirrors real repo |
|---|---|---|
| Java | `java-sample/` | `mfc-gwam/eb-ssms-bonus-unit-service` etc. |
| TypeScript | `ts-sample/` | `ngtszch_manulife/service-portal-test-agent` |

---

## Requirements / Prerequisites

Before testing this repository, make sure the following are in place:

### 1. GitHub Actions is enabled
This repository must allow GitHub Actions workflows to run.

### 2. GitHub Copilot and model access are available
The repository or organization must have access to:
- GitHub Copilot features needed for review
- GitHub Models / AI inference access for the workflow step using `actions/ai-inference@v1`

If your organization uses usage controls, quotas, or entitlements, make sure the selected model can be used by this repository.

### 3. Workflow permissions are allowed
The workflow requires these permissions:

- `contents: read`
- `pull-requests: write`
- `issues: write`
- `models: read`

These permissions must not be blocked by repository, organization, or enterprise policy.

### 4. Official Copilot review must be enabled separately
If you want to test the **dual-review approach** (`official review + custom workflow`), native GitHub Copilot code review must already be enabled at the organization or repository level.

Without that setup, only the custom workflow review comment will appear.

### 5. Pull Request must be ready for review
The custom workflow is configured to skip draft PRs.

To test it properly:
- open a normal PR, or
- convert a draft PR to **Ready for review**

### 6. The workflow file must exist on the target branch
The following file must be committed to the repository:

`/.github/workflows/copilot-pr-review.yml`

If it does not exist on the branch GitHub uses for workflow evaluation, the custom review will not run.

### 7. Repository comments must be allowed
The workflow posts or updates a PR comment.

Make sure repository settings and policies do not block workflow-based PR comments.

### 8. Reasonable PR content is needed for meaningful results
For best testing results:
- change actual code, not only documentation
- use files under `java-sample/` or `ts-sample/`
- include logic changes, validation changes, or behavior changes if possible

Small or non-code-only PRs may produce minimal review output.

---

## How code review works on every PR

### 1. Native Copilot code review
Configured at organization level via ruleset.

This provides:
- inline comments on changed lines
- code-level findings on the diff
- detailed suggestions close to the actual code

### 2. Custom workflow: Copilot PR Impact Review
Configured in this repository through:

`/.github/workflows/copilot-pr-review.yml`

This provides:
- one sticky summary comment per PR
- high-level review designed to **complement** native Copilot review
- focus on broader change impact rather than line-by-line duplication

The custom workflow always posts **three sections**:

#### a.) Review of the original repo (base branch)
A quick scan of the existing code in the touched area, highlighting baseline weaknesses or quality concerns relevant to this PR.

#### b.) Review of the committed changes in this PR
A focused review of the new changes, including:
- errors
- code smells
- security or reliability concerns
- higher-risk findings introduced by the diff

#### c.) Impact comparison between base and head
A summary of:
- which existing flows or callers may be affected
- possible regression risks
- what should be validated before merge

---

## Why both are enabled

This repository intentionally uses **both** review approaches.

### Native Copilot review is used for:
- inline technical review
- diff-level comments
- direct code suggestions

### Custom PR Impact Review is used for:
- cross-file impact analysis
- regression risk summary
- merge-readiness context
- a single easy-to-read overview for reviewers

This avoids relying on only one type of AI review and gives both:
- **detail**
- **big-picture impact**

---

## How to test

1. Create a branch from `main`
2. Edit anything in:
   - `java-sample/`
   - or `ts-sample/`
3. Open a PR against `main`
4. Confirm both review mechanisms run:
   - **Native Copilot review** posts inline comments if it finds issues
   - **Custom Copilot PR Impact Review** posts one summary comment

Expected time: both should usually appear within about **1 minute**

---

## Expected result on a PR

A PR should show:

- **inline Copilot review comments** from the official GitHub review feature
- **one sticky PR summary comment** from the custom workflow

These should **not do the same job**:

- official review = line-level findings
- custom workflow = summary + impact analysis

---

## Notes

- Draft PRs are skipped by the custom workflow
- The custom workflow updates the same comment instead of creating duplicates
- Human review is still required before approval and merge
