# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class HarborPosture(BaseModel):
    """Per-harbor posture rollup within one [`OrganizationWorkloadView`] — the
    SAME field shape as [`OrgPosture`]'s scan-derived counts, scoped one level
    narrower (harbor instead of org/platform/unattributed)."""

    critical: int

    exposed_with_critical: int

    fixable: int

    harbor_id: UUID

    high: int

    images: int

    no_policy: int

    stale_scans: int

    workloads: int

    harbor_slug: str | None = None
