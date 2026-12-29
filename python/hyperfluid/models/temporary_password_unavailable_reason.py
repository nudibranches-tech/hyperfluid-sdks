# this file is @generated
import typing as t

from ..serialization import StrEnum


class TemporaryPasswordUnavailableReason(StrEnum):
    """Why the caller cannot ask for a temporary password now."""

    IDENTITY_LOGIN_UNAVAILABLE = "identity_login_unavailable"
    RULE_FORBIDS = "rule_forbids"
    POOLER = "pooler"
    ROLE_CONFLICT = "role_conflict"
    FROZEN = "frozen"
    NOT_READY = "not_ready"


TemporaryPasswordUnavailableReasonLiteral: t.TypeAlias = t.Literal[
    "identity_login_unavailable",
    "rule_forbids",
    "pooler",
    "role_conflict",
    "frozen",
    "not_ready",
]
"""The values of :class:`TemporaryPasswordUnavailableReason`, which arguments take as plain strings too."""
