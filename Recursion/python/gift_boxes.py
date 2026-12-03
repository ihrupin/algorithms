"""
Recursion example #1: gift boxes.

The gift is inside the smallest of several nested boxes. Opening a box is
the same job every time ("look inside"), just on a smaller box, until
there is no box left to open.
"""


class Box:
    def __init__(self, gift=None, inside=None):
        self.gift = gift
        self.inside = inside


def open_box(box):
    # stop rule (base case): no smaller box inside, so this is the gift
    if box.inside is None:
        return box.gift
    # same job, smaller box
    return open_box(box.inside)


if __name__ == "__main__":
    # smallest box first, then wrap it in bigger and bigger boxes
    smallest = Box(gift="A watch")
    boxes = Box(inside=Box(inside=Box(inside=Box(inside=smallest))))

    print("Opening 5 nested boxes...")
    print("Found:", open_box(boxes))
