

### Testing Rules
- **Coverage**: Target 85%+ overall on any particular module been tested.
- **Change-driven test updates**: Every implementation, refactor, or bug fix MUST be accompanied by corresponding test additions/updates in the same change — never ship a behavior change without touching its tests.
    - Before considering a change complete, re-run the full test suite for the affected module (not just the touched test class) to confirm no downstream test silently broke or stopped covering real behavior.

### PR Description
- A PR description should have the structure of Title,  what this PR does, the Changes or features implemented, how to test and the type of change(New feature(s), refactor, bug,fix)
- the changes part should be summarized of the implementation in a paragraph form, and should not be a list of changes or features implemented
- When asked to summarize description, maintain the PR description structure


### Implementing a feature(s),refactoring or fixing a bug, the following steps should be followed:
1. Review if theres a current implementation of the feature or bug fix in the codebase, if there is, review it and understand why it was implemented that way and if it can be improved
2. If there is no current implementation, review the requirements and design the implementation approach
3. Implement the feature, refactor or fix the bug following the design approach and the coding conventions and patterns of the project
4. Maintain industry standards and best practices when implementing the feature, refactor or fixing the bug
5. Write unit tests to cover the new implementation, refactor or bug fix
6. Follow the SOLID, ACID and DRY principles when implementing the feature, refactor or fixing the bug
7. Propose an Architectural design approach for implementing the change (I need to review and make suggestions if necessary) before i refer you to 8 to start implementing the change
8. Wait for me to say "go on and implement" before you start implementing the change

### Do not do this
-Make commits without my permission
-Do not add yourself as a reviewer on PRs you create or as a collaborator on PRs you are assigned to review