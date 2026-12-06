# this file is @generated
import typing as t

from ..serialization import StrEnum


class ExplainReason(StrEnum):
    """Why a decision came out as it did, as far as the caller may be told: the
    layer of the policy that decided, never what it read."""

    ALLOWED = "allowed"
    NO_GRANT = "no_grant"
    EXPLICIT_DENY = "explicit_deny"
    GUARDRAIL_BLOCKED = "guardrail_blocked"
    UNAVAILABLE = "unavailable"


ExplainReasonLiteral: t.TypeAlias = t.Literal[
    "allowed", "no_grant", "explicit_deny", "guardrail_blocked", "unavailable"
]
"""The values of :class:`ExplainReason`, which arguments take as plain strings too."""
