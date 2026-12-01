# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeSessionPhaseDto(StrEnum):
    """The values of `CodeSessionPhaseDto`; others are kept as received."""

    PENDING = "pending"
    PROVISIONING = "provisioning"
    READY = "ready"
    SUSPENDED = "suspended"
    FAILED = "failed"
    TERMINATING = "terminating"


CodeSessionPhaseDtoLiteral: t.TypeAlias = t.Literal[
    "pending", "provisioning", "ready", "suspended", "failed", "terminating"
]
"""The values of :class:`CodeSessionPhaseDto`, which arguments take as plain strings too."""
