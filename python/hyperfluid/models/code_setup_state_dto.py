# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeSetupStateDto(StrEnum):
    """The values of `CodeSetupStateDto`; others are kept as received."""

    PENDING = "pending"
    RUNNING = "running"
    SUCCEEDED = "succeeded"
    FAILED = "failed"


CodeSetupStateDtoLiteral: t.TypeAlias = t.Literal[
    "pending", "running", "succeeded", "failed"
]
"""The values of :class:`CodeSetupStateDto`, which arguments take as plain strings too."""
