# this file is @generated
import typing as t

from ..serialization import StrEnum


class InstructionOutcome(StrEnum):
    """What became of an instruction."""

    BUILDING = "building"
    PROPOSED = "proposed"
    NEEDS_CHOICE = "needs_choice"
    ANSWERED = "answered"


InstructionOutcomeLiteral: t.TypeAlias = t.Literal[
    "building", "proposed", "needs_choice", "answered"
]
"""The values of :class:`InstructionOutcome`, which arguments take as plain strings too."""
