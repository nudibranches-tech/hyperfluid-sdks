# this file is @generated
import typing as t

from ..serialization import StrEnum


class ArgocdOperationPhase(StrEnum):
    """The values of `ArgocdOperationPhase`; others are kept as received."""

    RUNNING = "running"
    SUCCEEDED = "succeeded"
    FAILED = "failed"
    ERROR = "error"
    TERMINATING = "terminating"


ArgocdOperationPhaseLiteral: t.TypeAlias = t.Literal[
    "running", "succeeded", "failed", "error", "terminating"
]
"""The values of :class:`ArgocdOperationPhase`, which arguments take as plain strings too."""
