# this file is @generated
import typing as t

from ..serialization import StrEnum


class AccessInventorySort(StrEnum):
    """Sortable columns of the access inventory. No `sort` keeps the default
    order: by principal, then each principal's lines as they are read. That
    default compares names case-sensitively, while `principal` compares them
    case-insensitively, so the two can differ where only the case of a name's
    first letters tells principals apart."""

    PRINCIPAL = "principal"
    WHAT = "what"
    WHERE = "where"
    THROUGH = "through"
    ORIGIN = "origin"
    UNTIL = "until"
    CREATED = "created"


AccessInventorySortLiteral: t.TypeAlias = t.Literal[
    "principal", "what", "where", "through", "origin", "until", "created"
]
"""The values of :class:`AccessInventorySort`, which arguments take as plain strings too."""
