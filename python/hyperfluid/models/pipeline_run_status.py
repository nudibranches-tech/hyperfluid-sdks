# this file is @generated
import typing as t

from ..serialization import StrEnum


class PipelineRunStatus(StrEnum):
    """The values of `PipelineRunStatus`; others are kept as received."""

    PENDING = "pending"
    RUNNING = "running"
    COMPLETED = "completed"
    FAILED = "failed"


PipelineRunStatusLiteral: t.TypeAlias = t.Literal[
    "pending", "running", "completed", "failed"
]
"""The values of :class:`PipelineRunStatus`, which arguments take as plain strings too."""
