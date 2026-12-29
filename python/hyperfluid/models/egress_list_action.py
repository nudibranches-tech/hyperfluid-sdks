# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressListAction(StrEnum):
    """What happened to an egress list."""

    CREATED = "created"
    UPDATED = "updated"
    DELETED = "deleted"


EgressListActionLiteral: t.TypeAlias = t.Literal["created", "updated", "deleted"]
"""The values of :class:`EgressListAction`, which arguments take as plain strings too."""
