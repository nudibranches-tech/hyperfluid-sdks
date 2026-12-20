# this file is @generated
import typing as t

from ..serialization import StrEnum


class LlmAsyncJobState(StrEnum):
    """State of a job (section 4)."""

    VALIDATING = "validating"
    QUEUED = "queued"
    IN_PROGRESS = "in_progress"
    FINALIZING = "finalizing"
    COMPLETED = "completed"
    FAILED = "failed"
    CANCELLING = "cancelling"
    CANCELLED = "cancelled"
    EXPIRED = "expired"


LlmAsyncJobStateLiteral: t.TypeAlias = t.Literal[
    "validating",
    "queued",
    "in_progress",
    "finalizing",
    "completed",
    "failed",
    "cancelling",
    "cancelled",
    "expired",
]
"""The values of :class:`LlmAsyncJobState`, which arguments take as plain strings too."""
