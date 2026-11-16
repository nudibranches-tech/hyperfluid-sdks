# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScmCredentialState(StrEnum):
    """What the console, or the pod, found out about the credential."""

    VALID = "valid"
    EXPIRING_SOON = "expiring_soon"
    EXPIRED = "expired"
    REJECTED = "rejected"
    INSUFFICIENT_SCOPE = "insufficient_scope"
    RESTRICTED = "restricted"
    UNREACHABLE = "unreachable"
    RATE_LIMITED = "rate_limited"
    MISSING = "missing"
    NOT_CHECKABLE = "not_checkable"


ScmCredentialStateLiteral: t.TypeAlias = t.Literal[
    "valid",
    "expiring_soon",
    "expired",
    "rejected",
    "insufficient_scope",
    "restricted",
    "unreachable",
    "rate_limited",
    "missing",
    "not_checkable",
]
"""The values of :class:`ScmCredentialState`, which arguments take as plain strings too."""
