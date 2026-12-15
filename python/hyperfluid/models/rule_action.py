# this file is @generated
import typing as t

from ..serialization import StrEnum


class RuleAction(StrEnum):
    """What a history row records."""

    SEEDED = "seeded"
    CREATED = "created"
    UPDATED = "updated"
    DELETED = "deleted"


RuleActionLiteral: t.TypeAlias = t.Literal["seeded", "created", "updated", "deleted"]
"""The values of :class:`RuleAction`, which arguments take as plain strings too."""
