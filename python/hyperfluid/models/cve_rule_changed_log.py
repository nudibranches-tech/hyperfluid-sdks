# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .cve_rule_action import CveRuleAction


@dataclasses.dataclass(kw_only=True)
class CveRuleChangedLog(BaseModel):
    """Audit payload for a change of one of the organization's own CVE policy rules."""

    action: CveRuleAction

    resource_id: str
    """The rule's id, named `resource_id` so the audit-log API's
    `event->'data'->>'resource_id'` filter reaches this event."""

    rule_name: str
    """The rule's name after the change; for a deletion, the name it had."""
