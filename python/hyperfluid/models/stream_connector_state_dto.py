# this file is @generated
import typing as t

from ..serialization import StrEnum


class StreamConnectorStateDto(StrEnum):
    """The values of `StreamConnectorStateDto`; others are kept as received."""

    RUNNING = "running"
    PAUSED = "paused"
    STOPPED = "stopped"


StreamConnectorStateDtoLiteral: t.TypeAlias = t.Literal["running", "paused", "stopped"]
"""The values of :class:`StreamConnectorStateDto`, which arguments take as plain strings too."""
