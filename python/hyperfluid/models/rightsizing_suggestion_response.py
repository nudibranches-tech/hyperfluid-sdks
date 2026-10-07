# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resource_tier import ResourceTier
    from .rightsizing_direction import RightsizingDirection


@dataclasses.dataclass(kw_only=True)
class RightsizingSuggestionResponse(BaseModel):
    """The CPU rightsizing suggestion for one app (#3635 measures it, #3636
    surfaces it). `None` on `ContainerAppCrdSpecResponse` when this app has
    never been measured, has fewer than 48h of history, or
    `resource_mode != Advisory` — see [`classify_rightsizing`]."""

    entitlement_cpu_millis_at_measurement: int
    """The entitlement this app sold at measurement time — what "sized at"
    in the over-sized banner refers to. Deliberately the snapshot the
    measurement was actually taken against, not the (possibly since
    changed) live `entitlement_cpu_millis` above."""

    measured_at: datetime
    """When the #3635 job last measured this app."""

    direction: RightsizingDirection | None = None

    p95_cpu_millis: float | None = None
    """p95 CPU usage over the trailing 7 days, millicores. `None` when the
    job ran but the query returned no series."""

    recommended_at: datetime | None = None

    recommended_reserved_cpu_millis: int | None = None
    """The #3635 policy's last recommended `reserved_vcpu_millis`. `None`
    until 48h of history has cleared the guard for this app."""

    reservation_cpu_millis_at_measurement: int | None = None
    """The guaranteed reservation the measurement was classified against —
    `ResourceTier::cpu_request_millis` for the tier matching
    `entitlement_cpu_millis_at_measurement`, under this deployment's
    `CaasTierConfig`. What the under-sized banner's "guaranteed only …"
    figure is. `None` when `direction` is `None` (nothing was classified,
    so there is nothing this number would explain)."""

    suggested_tier: ResourceTier | None = None
