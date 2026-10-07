# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OrgPosture(BaseModel):
    """Per-org (or platform/unattributed bucket) aggregate posture tile."""

    best_risk_tier: int

    critical: int

    exposed_with_critical: int

    fixable: int

    high: int

    images: int

    no_policy: int

    stale_scans: int

    workloads: int

    name: str | None = None

    organization_id: UUID | None = None

    platform: bool | None = None
    """`true` for the platform bucket, `false` for unattributed, `None` for a
    real organization."""

    slug: str | None = None
