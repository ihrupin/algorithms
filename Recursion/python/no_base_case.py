"""
What happens without a stop rule: two mirrors facing each other.

Every call that is still waiting sits on the call stack. With no base
case the stack keeps growing until Python runs out of room and raises
a RecursionError (a "stack overflow" in most other languages).
"""


def forever(n):
    # no base case here on purpose - it never stops on its own
    return forever(n + 1)


if __name__ == "__main__":
    try:
        forever(1)
    except RecursionError:
        print("RecursionError: maximum recursion depth exceeded")
        print("This is what happens when a recursive function has no base case.")
