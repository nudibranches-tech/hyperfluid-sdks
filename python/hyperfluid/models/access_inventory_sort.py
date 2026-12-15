# this file is @generated
import typing as t

from ..serialization import StrEnum


class AccessInventorySort(StrEnum):
    """Sortable columns of the access inventory. No `sort` keeps the default
    order: by principal, then each principal's lines as they are read. That
    default compares names case-sensitively, while `principal` compares them
    case-insensitively, so the two can differ where only the case of a name's
    first letters tells principals apart.

    The server does not know the screen's translated labels, so the columns
    whose cell is a sentence sort on what the sentence is built from: `what` on
    the role's name or the permission key, `through` and `origin` on their
    kind. Empty values (an organization-wide line under `where`, access without
    an end under `until`, an unrecorded date or origin) come last in both
    directions."""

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
