# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .alert_level import AlertLevel
    from .cve_action import CveAction
    from .policy_mode import PolicyMode
    from .rule_conditions import RuleConditions
    from .rule_origin import RuleOrigin


@dataclasses.dataclass(kw_only=True)
class CveRule(BaseModel):
    """The `CveRule` object."""

    actions: list[CveAction]

    alert_level: AlertLevel

    conditions: RuleConditions

    enabled: bool

    grace_minutes: int
    """Minutes between first detection and enforcement. Alerts are never delayed."""

    id: str
    """`preset:<preset>:<slug>` for a preset rule, a UUID otherwise."""

    mode: PolicyMode

    name: str

    origin: RuleOrigin

    description: str | None = None

    organization_id: UUID | None = None

    workload_kinds: list[str] | None = None
    """Workload kinds the rule applies to (empty = every kind)."""
