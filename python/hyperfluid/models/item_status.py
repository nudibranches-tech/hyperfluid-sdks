# this file is @generated
import typing as t

from ..serialization import StrEnum


class ItemStatus(StrEnum):
    """Status of an item: `Accepted` when the organization's and the environment's lists both hold it,
    `Proposed` otherwise. Only `Accepted` items are open."""

    ACCEPTED = "Accepted"
    PROPOSED = "Proposed"


ItemStatusLiteral: t.TypeAlias = t.Literal["Accepted", "Proposed"]
"""The values of :class:`ItemStatus`, which arguments take as plain strings too."""
