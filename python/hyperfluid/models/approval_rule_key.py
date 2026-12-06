# this file is @generated
import typing as t

from ..serialization import StrEnum


class ApprovalRuleKey(StrEnum):
    """The approval rule a request resolves to: how many distinct approvers it
    needs. One key per family of request, so an organization can ask more of
    the sensitive ones."""

    PERMISSION = "permission"
    PERMISSION_SENSITIVE = "permission_sensitive"
    FEATURE = "feature"
    QUOTA = "quota"
    LLM_KEY_LIMIT = "llm_key_limit"
    SERVICE_ACCOUNT = "service_account"


ApprovalRuleKeyLiteral: t.TypeAlias = t.Literal[
    "permission",
    "permission_sensitive",
    "feature",
    "quota",
    "llm_key_limit",
    "service_account",
]
"""The values of :class:`ApprovalRuleKey`, which arguments take as plain strings too."""
