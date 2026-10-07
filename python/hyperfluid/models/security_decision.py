# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecurityDecision(StrEnum):
    """Security decision outcome."""

    ALLOW = "allow"
    DENY = "deny"


SecurityDecisionLiteral: t.TypeAlias = t.Literal["allow", "deny"]
"""The values of :class:`SecurityDecision`, which arguments take as plain strings too."""
