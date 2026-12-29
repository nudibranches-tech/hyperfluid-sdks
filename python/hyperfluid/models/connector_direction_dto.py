# this file is @generated
import typing as t

from ..serialization import StrEnum


class ConnectorDirectionDto(StrEnum):
    """The values of `ConnectorDirectionDto`; others are kept as received."""

    SOURCE = "source"
    SINK = "sink"


ConnectorDirectionDtoLiteral: t.TypeAlias = t.Literal["source", "sink"]
"""The values of :class:`ConnectorDirectionDto`, which arguments take as plain strings too."""
