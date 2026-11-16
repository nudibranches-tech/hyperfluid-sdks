# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .comparator import Comparator
    from .resource_kind import ResourceKind


@dataclasses.dataclass(kw_only=True)
class AlertRuleDto(BaseModel):
    """A rule plus its live evaluation, so the UI never has to reconstruct
    pending/firing from raw timestamps itself."""

    channel_ids: list[UUID]
    """Notification channels this rule delivers to. Empty: the rule follows
    its signal's routing (the bindings, else every enabled channel)."""

    comparator: Comparator

    created_at: datetime

    enabled: bool

    for_seconds: int

    id: UUID

    organization_id: UUID

    panel_id: str

    resource_kind: ResourceKind

    resource_name: str

    resource_ref: str

    state: str
    """"firing" | "pending" | "ok" | "unknown", derived here so every caller
    (console UI, CLI) renders the same thing without duplicating the rule."""

    updated_at: datetime

    critical_value: float | None = None

    last_error: str | None = None

    last_value: float | None = None

    warning_value: float | None = None
