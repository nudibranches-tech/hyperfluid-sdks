# this file is @generated
import typing as t

from ..serialization import StrEnum


class EdgeType(StrEnum):
    """The values of `EdgeType`; others are kept as received."""

    PROVIDES = "provides"
    USES = "uses"
    STORES_IN = "stores_in"


EdgeTypeLiteral: t.TypeAlias = t.Literal["provides", "uses", "stores_in"]
"""The values of :class:`EdgeType`, which arguments take as plain strings too."""
