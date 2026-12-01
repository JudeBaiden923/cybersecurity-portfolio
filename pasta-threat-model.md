# Threat Modeling a Sneaker Marketplace App

**Google Cybersecurity Certificate · Simulated case study**

**Launch recommendation:** Hold launch until the team verifies that product search keeps queries and user input separate, accounts and sessions are protected, and checkout keeps raw card data out of the app.

## 1–2. Business objectives and technical scope

The marketplace needs to make it easy to manage an account while protecting personal information, help buyers contact and rate sellers, and process purchases quickly with several payment options.

I prioritized the API because it handles requests for search, accounts, messaging, and checkout. The API should validate incoming data, use TLS in transit, and enforce authentication and record-level authorization wherever it handles private information.

## 3. Product search data flow

```mermaid
flowchart LR
    U[User] -->|Search terms| S[Product search]
    S -->|Inventory query| D[(Listings database)]
    D -->|Current inventory| S
    S -->|Matching listings| U
```

The search response should contain public listing details only. The course diagram covers product search. Sign-in and checkout require their own data flow reviews.

## 4–6. Threats, vulnerabilities, and attack modeling

The attacker’s goal in the course attack tree is access to user data. The two branches highlight different safeguards.

| Threat | Vulnerability | Proposed control |
| --- | --- | --- |
| SQL injection | Search input is incorporated into SQL without parameter binding. | Use parameterized queries. |
| Session hijacking | Inadequate protection or expiration of session tokens. | Protect tokens in transit and storage, enforce expiration, and invalidate sessions at sign-out. |

The course tree links weak login credentials to its session branch. Weak credentials more directly enable account takeover, so login security and session security need separate checks.

## 7. Risk reduction and launch criteria

1. Review the product search code for parameterized queries and confirm search responses expose public listing fields only.
2. Verify that session tokens are protected, expire as intended, and become invalid after sign-out.
3. Replace plain SHA-256 password hashing with salted Argon2id and verify the password storage configuration.
4. Use a payment provider’s tokenized checkout and confirm that raw card numbers stay out of app storage and logs.

Reassess launch readiness after the team verifies these controls.
