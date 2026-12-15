# this file is @generated
import typing as t

from ..serialization import StrEnum


class DescribeArea(StrEnum):
    """What a proposal describes, as the Change's Spec tab filters it (`?describe=<area>`)."""

    PARTS = "parts"
    DATA = "data"
    INTERFACES = "interfaces"
    DECISIONS = "decisions"
    SCREENS = "screens"
    ROLES = "roles"
    TERMS = "terms"
    RULES = "rules"


DescribeAreaLiteral: t.TypeAlias = t.Literal[
    "parts", "data", "interfaces", "decisions", "screens", "roles", "terms", "rules"
]
"""The values of :class:`DescribeArea`, which arguments take as plain strings too."""
