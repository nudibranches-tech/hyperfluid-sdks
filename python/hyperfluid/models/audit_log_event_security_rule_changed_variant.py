# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .security_rule_changed_log import SecurityRuleChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventSecurityRuleChangedVariant(BaseModel):
    """A member changed one of the organization's own security rules from the console (the
    retention of deferred inference, ADR-0100). Written after the change, best-effort like
    the other rows that follow a write already made. The actor is the request's `oauth_id`."""

    data: SecurityRuleChangedLog

    type: t.Literal["security_rule_changed"] = "security_rule_changed"
