# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .direct_access_change_bypassed_rule_log import (
        DirectAccessChangeBypassedRuleLog,
    )


@dataclasses.dataclass(kw_only=True)
class AuditLogEventDirectAccessChangeBypassedRuleVariant(BaseModel):
    """Access was granted directly, without a request, where the organization's rule requires two approvers."""

    data: DirectAccessChangeBypassedRuleLog

    type: t.Literal["direct_access_change_bypassed_rule"] = (
        "direct_access_change_bypassed_rule"
    )
