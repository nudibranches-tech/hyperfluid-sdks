# this file is @generated
import typing as t

from ..serialization import StrEnum


class LinkKind(StrEnum):
    """The values of `LinkKind`; others are kept as received."""

    SERVES = "serves"
    STORES_IN = "stores_in"
    USES = "uses"
    PROVIDES = "provides"


LinkKindLiteral: t.TypeAlias = t.Literal["serves", "stores_in", "uses", "provides"]
"""The values of :class:`LinkKind`, which arguments take as plain strings too."""
