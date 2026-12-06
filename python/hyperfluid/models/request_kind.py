# this file is @generated
import typing as t

from ..serialization import StrEnum


class RequestKind(StrEnum):
    """The values of `RequestKind`; others are kept as received."""

    PERMISSION = "permission"
    FEATURE = "feature"
    QUOTA = "quota"
    LLM_KEY_LIMIT = "llm_key_limit"
    APPROVAL_RULE_CHANGE = "approval_rule_change"
    ROLE_CHANGE = "role_change"
    SERVICE_ACCOUNT_ACCESS = "service_account_access"


RequestKindLiteral: t.TypeAlias = t.Literal[
    "permission",
    "feature",
    "quota",
    "llm_key_limit",
    "approval_rule_change",
    "role_change",
    "service_account_access",
]
"""The values of :class:`RequestKind`, which arguments take as plain strings too."""
