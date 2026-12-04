# Pair Git Exercise — Merge Conflict Resolution & Rebase

## Objective
In pairs (Student A and Student B), both students edit the same file on separate branches, trigger and resolve a merge conflict on `main`, and then rebase a second branch onto the updated `main`.

## Workflow Executed
1. **Shared Baseline (`main`):** Initialized `PaymentPolicy.java` with a shared gateway fee banner line.
2. **Parallel Pair Edits on the Same Line:**
   - **Student A (`feature/student-a-card`):** Updated the banner to `"Gateway Mode: Card Processing Enabled"`.
   - **Student B (`feature/student-b-upi`):** Updated the **same line** to `"Gateway Mode: UPI Instant Pay Enabled"`.
   - **Second Branch from Old `main` (`feature/student-b-audit-log`):** Created before merging so it lags behind `main` and adds `AuditLogger.java`.
3. **Merge Conflict & Resolution:**
   - Merged `feature/student-a-card` into `main` cleanly.
   - Merged `feature/student-b-upi` into `main` → Git reported `CONFLICT (content): Merge conflict in PaymentPolicy.java`.
   - Resolved conflict by combining both features (`"Gateway Mode: Card + UPI Processing Enabled"`), removing conflict markers, running `git add PaymentPolicy.java`, and committing the merge.
4. **Rebase Second Branch onto `main`:**
   - Checked out `feature/student-b-audit-log` and ran `git rebase main` so its commit replayed cleanly on top of the resolved `main` commit.
   - Fast-forward merged `feature/student-b-audit-log` into `main` (`git merge feature/student-b-audit-log`), yielding a clean history.
