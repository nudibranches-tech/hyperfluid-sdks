# this file is @generated
import typing as t

from ..serialization import StrEnum


class LogLevel(StrEnum):
    """Log severity filter."""

    ERROR = "error"
    WARN = "warn"
    INFO = "info"
    DEBUG = "debug"


LogLevelLiteral: t.TypeAlias = t.Literal["error", "warn", "info", "debug"]
"""The values of :class:`LogLevel`, which arguments take as plain strings too."""
