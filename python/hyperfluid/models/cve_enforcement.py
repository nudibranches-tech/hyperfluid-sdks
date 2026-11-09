# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .alert_level import AlertLevel
    from .cve_action import CveAction
    from .enforcement_status import EnforcementStatus
    from .policy_mode import PolicyMode
    from .rule_match import RuleMatch


@dataclasses.dataclass(kw_only=True)
class CveEnforcement(BaseModel):
    """One (workload, rule) violation and what was done about it."""

    actions: list[CveAction]

    alert_level: AlertLevel

    attribution: str
    """`organization` | `platform` | `unattributed`."""

    first_seen_at: datetime

    id: UUID

    last_evaluated_at: datetime

    matched: RuleMatch

    mode: PolicyMode

    namespace: str

    rule_id: str

    rule_name: str

    status: EnforcementStatus

    summary: str
    """One line: the matched CVEs and the highest score."""

    workload_kind: str

    workload_name: str

    applied_at: datetime | None = None

    enforce_at: datetime | None = None

    harbor_id: UUID | None = None

    organization_id: UUID | None = None

    quarantine_name: str | None = None

    released_at: datetime | None = None

    status_message: str | None = None
