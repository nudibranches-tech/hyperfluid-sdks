# this file is @generated
import typing as t

from ..serialization import StrEnum


class Effect(StrEnum):
    """Whether a grant confers or withdraws access. Deny is evaluated with strict
    precedence: any matching deny overrides every allow (see the Rego)."""

    ALLOW = "allow"
    DENY = "deny"


EffectLiteral: t.TypeAlias = t.Literal["allow", "deny"]
"""The values of :class:`Effect`, which arguments take as plain strings too."""
