# Finance & Subscription Tracker

## I. System Definition

The **Personal Finance & Subscription Tracker** is a Spring Boot application designed to help families manage subscriptions, track expenses by category, and monitor their financial health against their monthly income.


## II. Business Requirements

1. **User Profile Management**: Family members can register with their name, email, and monthly income to enable personalized financial tracking.

2. **Subscription Management**: Users must be able to perform basic CRUD operations on subscription records (e.g., Netflix, Spotify) with price, billing frequency (Monthly, Yearly), and renewal dates.

3. **Category & Budget Tracking**: Every subscription can be assigned to a category, and users can set spending limits per category to control expenses.

4. **Payment Method Registry**: Users have the possibility link subscriptions to specific payment methods (e.g., Credit Card, PayPal, Bank Transfer) for a more organized tracking.

5. **Financial Dashboard**: The system must calculate disposable income, total monthly costs (normalizing yearly subscriptions), and identify upcoming renewals within 7 days.

6. **Email Notification System**: The application shall send automated email reminders to users 3 days before a subscription renewal date.

7. **Multi-Currency Support**: Users must be able to add subscriptions in different currencies, with automatic conversion to their base currency using live exchange rates.

8. **Subscription Sharing**: Family members can split subscription costs, tracking each person's share of shared services.

9. **Export Reports**: The system must allow users to export their financial data (subscriptions, transactions, budgets) to PDF or CSV formats.

10. **Analytics Dashboard**: The application should provide visual charts and graphs showing spending trends, category breakdowns, and month-over-month comparisons.

## III. MVP Phase Functionality

The following features represent the core functionality implemented for the MVP phase:

### Feature 1: User Profile Management
**Service Bean:** `UserService`  
**API:** `/api/users`

Allows creating and managing profiles, which serve as the foundation for all financial tracking. Each user has a name, unique email, and a defined monthly income that is used to calculate disposable income.

**Business Logic:**
- Users register with a name, validated email format, and monthly income
- Monthly income must be a positive value
- An user can have multiple subscriptions, categories, and payment methods linked to their account

---

### Feature 2: Subscription Management
**Service Bean:** `SubscriptionService`  
**API:** `/api/subscriptions`

Core CRUD functionality for managing recurring subscription costs. Each subscription tracks the name, price, billing frequency (Monthly/Yearly), and renewal date.

**Business Logic:**
- Subscriptions are linked to a user, and can be linked or re-linked to a category, and payment method
- Price must be positive, and billing frequency determines how costs are normalized for monthly calculations
- Renewal date is tracked to identify upcoming renewals (which in our case are subscriptions due within 7 days)

---

### Feature 3: Category & Budget Tracking
**Service Beans:** `CategoryService`, `BudgetService`  
**API:** `/api/categories`, `/api/budgets`

Organizes subscriptions into meaningful categories (e.g., "Entertainment", "Utilities", "Productivity") and allows users to set spending limits per category.

**Business Logic:**
- Categories group subscriptions for better organization
- Budgets are linked to categories and track current spending against a set limit
- When subscriptions are added/removed, the budget's current spending is automatically updated
- Yearly subscription costs are converted to monthly equivalents (divided by 12) for budget tracking 

---

### Feature 4: Payment Method & Transaction Registry
**Service Beans:** `PaymentMethodService`, `TransactionService`  
**API:** `/api/payment-methods`, `/api/transactions`

Manages different payment sources and maintains a history of all subscription transactions.

**Business Logic:**
- Payment methods store type (Credit Card, PayPal, Bank Transfer) and details for clarity (e.g., "Visa ending in 1234")
- Each subscription is linked to one payment method
- Transactions record payment history with amount and transaction date for each subscription

---

### Feature 5: Financial Dashboard
**Service Bean:** `FinanceService`  
**API:** `/api/finance`

Aggregates data to provide users with a clear picture of their financial health regarding subscriptions.

**Business Logic:**
- **Disposable Income Calculation:** Subtracts total monthly subscription costs from user's monthly income
- **Monthly Cost Normalization:** Yearly subscriptions are divided by 12 to get the monthly equivalent
- **Upcoming Renewals:** Identifies subscriptions with renewal date within the next 7 days

For MVP Features walkthrough please use `App Walkthrough` collection from **`FinanceTracker_postman.json`** file.

## Database Schema

![Database Schema](./Database_Schema.png)