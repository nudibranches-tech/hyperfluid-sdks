# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .comparator import Comparator
    from .resource_kind import ResourceKind


@dataclasses.dataclass(kw_only=True)
class AlertRuleBody(BaseModel):
    """Write payload; maps 1:1 to [`AlertRuleInput`]."""

    comparator: Comparator

    panel_id: str
    """`PanelSpec::id` from the catalog, e.g. `trino_queued_queries` — see
    `GET /alertable-panels`."""

    resource_kind: ResourceKind

    resource_name: str

    resource_ref: str
    """The console-side identity of the watched resource — the same value the
    Monitoring page resolves to a `MonitoringTarget` for this kind."""

    critical_value: float | None | Unset = UNSET

    enabled: bool | None = None

    for_seconds: int | None = None
    """Mirrors the column's own default: vmalert-style rules are usually left
    at five minutes unless a customer has a reason to tighten or loosen it."""

    warning_value: float | None | Unset = UNSET
