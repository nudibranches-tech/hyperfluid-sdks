# this file is @generated
import typing as t

from ..serialization import StrEnum


class AssigneeKind(StrEnum):
    """The values of `AssigneeKind`; others are kept as received."""

    USER = "user"
    GROUP = "group"
    PRODUCT_ROLE = "product_role"
    AI = "ai"


AssigneeKindLiteral: t.TypeAlias = t.Literal["user", "group", "product_role", "ai"]
"""The values of :class:`AssigneeKind`, which arguments take as plain strings too."""
