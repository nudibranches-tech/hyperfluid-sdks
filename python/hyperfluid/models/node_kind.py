# this file is @generated
import typing as t

from ..serialization import StrEnum


class NodeKind(StrEnum):
    """The values of `NodeKind`; others are kept as received."""

    GROUP = "group"
    PRODUCT = "product"
    PART = "part"


NodeKindLiteral: t.TypeAlias = t.Literal["group", "product", "part"]
"""The values of :class:`NodeKind`, which arguments take as plain strings too."""
