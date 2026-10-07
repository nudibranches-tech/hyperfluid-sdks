# this file is @generated
import typing as t

from ..serialization import StrEnum


class LogLevel(StrEnum):
    """Log severity filter (ADR-0020, Decision 3).

    Maps to a STATIC LogsQL clause (see `logsql::level_clause`) — it never
    interpolates user text, so it adds zero injection surface. The mapping is a
    case-insensitive prefix-token heuristic over the unstructured message text
    (platform binaries do not emit structured levels — see the ADR non-goals),
    so false positives (a line merely containing the word "error") are accepted."""

    ERROR = "error"
    WARN = "warn"
    INFO = "info"
    DEBUG = "debug"


LogLevelLiteral: t.TypeAlias = t.Literal["error", "warn", "info", "debug"]
"""The values of :class:`LogLevel`, which arguments take as plain strings too."""
