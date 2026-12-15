# this file is @generated
import typing as t

from ..serialization import StrEnum


class PlanTaskStatus(StrEnum):
    """The values of `PlanTaskStatus`; others are kept as received."""

    TODO = "todo"
    RUNNING = "running"
    DONE = "done"
    FAILED = "failed"
    CANCELLED = "cancelled"


PlanTaskStatusLiteral: t.TypeAlias = t.Literal[
    "todo", "running", "done", "failed", "cancelled"
]
"""The values of :class:`PlanTaskStatus`, which arguments take as plain strings too."""
