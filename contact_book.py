"""A menu-driven contact book stored in contacts.json."""

import json
from pathlib import Path

CONTACTS_FILE = Path("contacts.json")


def load_contacts():
    """Load contacts, starting with an empty list if the file is missing or invalid."""
    try:
        with CONTACTS_FILE.open("r", encoding="utf-8") as file:
            contacts = json.load(file)
        if isinstance(contacts, list) and all(
            isinstance(contact, dict) for contact in contacts
        ):
            return contacts
    except (OSError, json.JSONDecodeError):
        pass

    return []


def save_contacts(contacts):
    """Save contacts to the JSON file."""
    with CONTACTS_FILE.open("w", encoding="utf-8") as file:
        json.dump(contacts, file, indent=2, ensure_ascii=False)


def add_contact(contacts):
    name = input("Name: ").strip()
    if not name:
        print("Name cannot be empty.")
        return

    phone = input("Phone: ").strip()
    email = input("Email: ").strip()

    contacts.append({"name": name, "phone": phone, "email": email})
    save_contacts(contacts)
    print("Contact added.")


def list_contacts(contacts):
    if not contacts:
        print("No contacts found.")
        return

    for number, contact in enumerate(contacts, start=1):
        print(
            f"{number}. {contact.get('name', '')} | "
            f"Phone: {contact.get('phone', '')} | "
            f"Email: {contact.get('email', '')}"
        )


def search_contacts(contacts):
    query = input("Search name: ").strip().casefold()
    matches = [
        contact for contact in contacts
        if query in contact.get("name", "").casefold()
    ]

    if matches:
        list_contacts(matches)
    else:
        print("No matching contacts found.")


def choose_contact(contacts):
    list_contacts(contacts)
    if not contacts:
        return None

    try:
        number = int(input("Contact number: "))
        if 1 <= number <= len(contacts):
            return number - 1
    except ValueError:
        pass

    print("Invalid contact number.")
    return None


def edit_contact(contacts):
    index = choose_contact(contacts)
    if index is None:
        return

    contact = contacts[index]
    print("Press Enter to keep the current value.")

    name = input(f"Name [{contact.get('name', '')}]: ").strip()
    phone = input(f"Phone [{contact.get('phone', '')}]: ").strip()
    email = input(f"Email [{contact.get('email', '')}]: ").strip()

    if name:
        contact["name"] = name
    if phone:
        contact["phone"] = phone
    if email:
        contact["email"] = email

    save_contacts(contacts)
    print("Contact updated.")


def delete_contact(contacts):
    index = choose_contact(contacts)
    if index is None:
        return

    removed = contacts.pop(index)
    save_contacts(contacts)
    print(f"Deleted {removed.get('name', 'contact')}.")


def main():
    contacts = load_contacts()

    while True:
        print(
            "\nContact Book\n"
            "1. Add contact\n"
            "2. List contacts\n"
            "3. Search contacts\n"
            "4. Edit contact\n"
            "5. Delete contact\n"
            "6. Quit"
        )
        choice = input("Choose an option: ").strip()

        if choice == "1":
            add_contact(contacts)
        elif choice == "2":
            list_contacts(contacts)
        elif choice == "3":
            search_contacts(contacts)
        elif choice == "4":
            edit_contact(contacts)
        elif choice == "5":
            delete_contact(contacts)
        elif choice == "6":
            print("Goodbye.")
            break
        else:
            print("Choose a number from 1 to 6.")


if __name__ == "__main__":
    main()