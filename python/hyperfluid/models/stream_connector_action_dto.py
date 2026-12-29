# this file is @generated
import typing as t

from ..serialization import StrEnum


class StreamConnectorActionDto(StrEnum):
    """The values of `StreamConnectorActionDto`; others are kept as received."""

    PAUSE = "pause"
    RESUME = "resume"
    STOP = "stop"
    RESTART = "restart"
    RESNAPSHOT = "resnapshot"


StreamConnectorActionDtoLiteral: t.TypeAlias = t.Literal[
    "pause", "resume", "stop", "restart", "resnapshot"
]
"""The values of :class:`StreamConnectorActionDto`, which arguments take as plain strings too."""
