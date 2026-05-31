System Demonstration & Terminal Logs

### Successful Registration Flow
New User registration
Enter account holdername
Krishna Sah
Enter Bank account Number
012232115
Enter password
1235
Enter Amount
20520142
-----Customer Details-----
Customer Name: Krishna Sah
 Account Number: 0012232115
 Account Password is: 1235
 Available balance is: Rs. 20520142.00

## Violation Handling
Enter account holdername
krishna Sah
Invalid! Wrong input
Registration Cancelled, Please try again

### Account number must not be in alphanumeric text

Enter Bank account Number
abc-0120
Invalid! Account number must be numeric digit only
Registration Cancelled, Please try again

## Projece workflow

┌──────────────────────────────┐
│  Phase 1: Core Logic (Done)  │ ──► Memory-isolated validation gateways
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│  Phase 2: Persistence Layer  │ ──► Hibernate ORM mapping to secure MySQL instance
└──────────────┬───────────────┘
               │
               ▼
┌──────────────────────────────┐
│  Phase 3: Privacy-Safe AI    │ ──► Localized LLM recommendation engine 
└──────────────────────────────┘     (PII masked via anonymization pipeline)

