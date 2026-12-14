# this file is @generated
import typing as t

from ..serialization import StrEnum


class InstructionState(StrEnum):
    """Where an instruction stands."""

    READING = "reading"
    NEEDS_CHOICE = "needs_choice"
    PROPOSED = "proposed"
    KEPT = "kept"
    DROPPED = "dropped"
    WORKING = "working"
    DONE = "done"
    FAILED = "failed"
    STOPPED = "stopped"
    ANSWERED = "answered"


InstructionStateLiteral: t.TypeAlias = t.Literal[
    "reading",
    "needs_choice",
    "proposed",
    "kept",
    "dropped",
    "working",
    "done",
    "failed",
    "stopped",
    "answered",
]
"""The values of :class:`InstructionState`, which arguments take as plain strings too."""
