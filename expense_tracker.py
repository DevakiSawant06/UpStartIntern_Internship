"""Collect expenses, summarize them by category, and export them to CSV."""

import csv
from datetime import date
from decimal import Decimal, InvalidOperation


def read_amount():
    """Read a positive amount with up to two decimal places."""
    while True:
        value = input("Amount: ").strip()
        try:
            amount = Decimal(value)
            if not amount.is_finite() or amount <= 0:
                raise InvalidOperation
            if amount.as_tuple().exponent < -2:
                raise InvalidOperation
            return amount.quantize(Decimal("0.01"))
        except (InvalidOperation, ValueError):
            print("Enter a positive amount with no more than two decimal places.")


def total_by_category(expenses):
    """Return spending totals keyed by category."""
    totals = {}
    for expense in expenses:
        category = expense["category"]
        totals[category] = totals.get(category, Decimal("0.00")) + Decimal(
            expense["amount"]
        )
    return totals


def save_expenses(expenses, filename="expenses.csv"):
    """Write expense dictionaries to a CSV file."""
    with open(filename, "w", newline="", encoding="utf-8") as csv_file:
        writer = csv.DictWriter(
            csv_file, fieldnames=["date", "category", "amount"]
        )
        writer.writeheader()
        writer.writerows(expenses)


def main():
    expenses = []
    print("Enter an expense, or leave the date blank to finish.")

    while True:
        date_text = input("Date (YYYY-MM-DD): ").strip()
        if not date_text:
            break

        try:
            expense_date = date.fromisoformat(date_text).isoformat()
        except ValueError:
            print("Enter a valid date in YYYY-MM-DD format.")
            continue

        category = input("Category: ").strip()
        while not category:
            print("Category cannot be empty.")
            category = input("Category: ").strip()

        amount = read_amount()
        expenses.append({
            "date": expense_date,
            "category": category,
            "amount": str(amount),
        })
        print("Expense added.\n")

    if not expenses:
        print("No expenses entered; no CSV file was created.")
        return

    save_expenses(expenses)

    print("\nTotals by category")
    for category, total in sorted(total_by_category(expenses).items()):
        print(f"{category}: {total:.2f}")

    print(f"\nSaved {len(expenses)} expense(s) to expenses.csv")


if __name__ == "__main__":
    main()