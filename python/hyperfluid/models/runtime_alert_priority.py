# this file is @generated
import typing as t

from ..serialization import StrEnum


class RuntimeAlertPriority(StrEnum):
    """Priority of a runtime alert, from the most to the least severe."""

    EMERGENCY = "emergency"
    ALERT = "alert"
    CRITICAL = "critical"
    ERROR = "error"
    WARNING = "warning"
    NOTICE = "notice"
    INFORMATIONAL = "informational"
    DEBUG = "debug"


RuntimeAlertPriorityLiteral: t.TypeAlias = t.Literal[
    "emergency",
    "alert",
    "critical",
    "error",
    "warning",
    "notice",
    "informational",
    "debug",
]
"""The values of :class:`RuntimeAlertPriority`, which arguments take as plain strings too."""
