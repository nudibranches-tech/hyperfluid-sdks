# this file is @generated
import typing as t

from ..serialization import StrEnum


class EmailAuthPolicy(StrEnum):
    """How the pipeline responds to email authentication failures (SPF/DKIM/DMARC).
    Verdicts are always recorded in attachment metadata regardless of policy."""

    PERMISSIVE = "permissive"
    REJECT_ON_DMARC_FAIL = "reject_on_dmarc_fail"
    REJECT_ON_ANY_AUTH_FAIL = "reject_on_any_auth_fail"


EmailAuthPolicyLiteral: t.TypeAlias = t.Literal[
    "permissive", "reject_on_dmarc_fail", "reject_on_any_auth_fail"
]
"""The values of :class:`EmailAuthPolicy`, which arguments take as plain strings too."""
