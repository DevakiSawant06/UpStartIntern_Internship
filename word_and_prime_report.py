"""Report on a sentence and check whether a number is prime."""


def count_words(sentence):
    """Return the number of whitespace-separated words in a sentence."""
    return len(sentence.split())


def find_longest_word(sentence):
    """Return the longest word, or an empty string if there are no words."""
    words = sentence.split()
    return max(words, key=len, default="")


def reverse_sentence(sentence):
    """Return the sentence with its characters in reverse order."""
    return sentence[::-1]


def is_prime(number):
    """Return True when number is prime, otherwise False."""
    if number < 2:
        return False

    divisor = 2
    while divisor * divisor <= number:
        if number % divisor == 0:
            return False
        divisor += 1

    return True


def read_integer(prompt):
    """Keep asking until the user enters a whole number."""
    while True:
        try:
            return int(input(prompt))
        except ValueError:
            print("Please enter a whole number.")


def main():
    sentence = input("Enter a sentence: ")

    print("\nSentence report")
    print(f"Word count: {count_words(sentence)}")
    print(f"Longest word: {find_longest_word(sentence) or '(none)'}")
    print(f"Reversed sentence: {reverse_sentence(sentence)}")

    number = read_integer("\nEnter a whole number to check: ")
    result = "prime" if is_prime(number) else "not prime"
    print(f"Prime check: {number} is {result}.")


if __name__ == "__main__":
    main()