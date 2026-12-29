# this file is @generated
import typing as t

from ..serialization import StrEnum


class CveRuleAction(StrEnum):
    """What a member did to a CVE policy rule of their organization."""

    CREATED = "created"
    UPDATED = "updated"
    DELETED = "deleted"


CveRuleActionLiteral: t.TypeAlias = t.Literal["created", "updated", "deleted"]
"""The values of :class:`CveRuleAction`, which arguments take as plain strings too."""
