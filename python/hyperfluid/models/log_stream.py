# this file is @generated
import typing as t

from ..serialization import StrEnum


class LogStream(StrEnum):
    """CRI log stream a line was emitted on. Maps to a STATIC exact `stream:="…"`
    LogsQL filter (the value comes from this closed enum, never user text)."""

    STDOUT = "stdout"
    STDERR = "stderr"


LogStreamLiteral: t.TypeAlias = t.Literal["stdout", "stderr"]
"""The values of :class:`LogStream`, which arguments take as plain strings too."""
