# this file is @generated
import typing as t

from ..serialization import StrEnum


class TopDimension(StrEnum):
    """Grouping dimension for `GET .../bifrost/top`."""

    TABLE = "table"
    PRINCIPAL = "principal"
    PROTOCOL = "protocol"
    TIER = "tier"


TopDimensionLiteral: t.TypeAlias = t.Literal["table", "principal", "protocol", "tier"]
"""The values of :class:`TopDimension`, which arguments take as plain strings too."""
