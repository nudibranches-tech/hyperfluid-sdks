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
    """The CPU rightsizing suggestion for one app. Absent when
    this app has never been measured, has fewer than 48h of history, or when its `resource_mode` is
    not `Advisory`."""

    entitlement_cpu_millis_at_measurement: int
    """The entitlement this app sold at measurement time — what "sized at"
    in the over-sized banner refers to. Deliberately the snapshot the
    measurement was actually taken against, not the (possibly since
    changed) live `entitlement_cpu_millis` above."""

    measured_at: datetime
    """When this app was last measured."""

    direction: RightsizingDirection | None = None

    p95_cpu_millis: float | None = None
    """p95 CPU usage over the trailing 7 days, millicores. Absent when the
    job ran but the query returned no series."""

    recommended_at: datetime | None = None

    recommended_reserved_cpu_millis: int | None = None
    """The last recommended CPU reservation, in millicores. Absent until there are 48h of history
    for this app."""

    reservation_cpu_millis_at_measurement: int | None = None
    """The guaranteed CPU reservation the measurement was compared with, in millicores. Absent when
    `direction` is absent."""

    suggested_tier: ResourceTier | None = None
