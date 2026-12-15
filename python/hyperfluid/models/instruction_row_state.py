# this file is @generated
import typing as t

from ..serialization import StrEnum


class InstructionRowState(StrEnum):
    """Where an instruction stands, as its row says."""

    READING = "reading"
    BUILDING = "building"
    PROPOSED = "proposed"
    NEEDS_CHOICE = "needs_choice"
    FAILED = "failed"
    ANSWERED = "answered"


InstructionRowStateLiteral: t.TypeAlias = t.Literal[
    "reading", "building", "proposed", "needs_choice", "failed", "answered"
]
"""The values of :class:`InstructionRowState`, which arguments take as plain strings too."""
