# this file is @generated
import typing as t

from ..serialization import StrEnum


class InvariantId(StrEnum):
    """The invariants of the Plan: what a machine checks, and nothing else."""

    I1 = "I1"
    I2 = "I2"
    I3 = "I3"
    I5 = "I5"
    I6 = "I6"
    I7 = "I7"
    I8 = "I8"
    I9 = "I9"


InvariantIdLiteral: t.TypeAlias = t.Literal[
    "I1", "I2", "I3", "I5", "I6", "I7", "I8", "I9"
]
"""The values of :class:`InvariantId`, which arguments take as plain strings too."""
