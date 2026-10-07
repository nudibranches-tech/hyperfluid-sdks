# this file is @generated
import typing as t

from ..serialization import StrEnum


class RunnerFlavorName(StrEnum):
    """A named rung's identity in the catalog."""

    S = "s"
    M = "m"
    L = "l"
    XL = "xl"
    C2 = "c2"
    C3 = "c3"
    C4 = "c4"
    C8 = "c8"


RunnerFlavorNameLiteral: t.TypeAlias = t.Literal[
    "s", "m", "l", "xl", "c2", "c3", "c4", "c8"
]
"""The values of :class:`RunnerFlavorName`, which arguments take as plain strings too."""
