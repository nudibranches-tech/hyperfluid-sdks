# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeQueueWait(StrEnum):
    """Why a queued message is not sent yet."""

    ENVIRONMENT = "environment"
    TURN_END = "turn_end"


CodeQueueWaitLiteral: t.TypeAlias = t.Literal["environment", "turn_end"]
"""The values of :class:`CodeQueueWait`, which arguments take as plain strings too."""
