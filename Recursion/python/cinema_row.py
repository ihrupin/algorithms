"""
Recursion example #2: which row am I in?

In a dark cinema you can't count the rows, but you can ask the person
sitting in front of you. They ask the person in front of them, and so
on, until someone has nobody in front: that person is in row 1. Each
answer then travels back up the chain, adding 1 along the way.
"""


class Person:
    def __init__(self, name, in_front=None):
        self.name = name
        self.in_front = in_front


def my_row(person):
    # stop rule (base case): nobody in front, so this is row 1
    if person.in_front is None:
        return 1
    # same question, one row closer to the front
    return my_row(person.in_front) + 1


if __name__ == "__main__":
    lily = Person("Lily")                 # row 1, nobody in front
    theo = Person("Theo", in_front=lily)
    nora = Person("Nora", in_front=theo)
    zoe = Person("Zoe", in_front=nora)
    maya = Person("Maya", in_front=zoe)   # the one asking

    print(f"{maya.name} is in row {my_row(maya)}")
