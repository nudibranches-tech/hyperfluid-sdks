# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .cve_rule_changed_log import CveRuleChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventCveRuleChangedVariant(BaseModel):
    """A member created, updated or deleted one of the organization's own CVE policy rules. The actor is the request's `oauth_id`. A platform administrator's change,
    to an organization's rule included, is a `PlatformAdminAction`."""

    data: CveRuleChangedLog

    type: t.Literal["cve_rule_changed"] = "cve_rule_changed"
