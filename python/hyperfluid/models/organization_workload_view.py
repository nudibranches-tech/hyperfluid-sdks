# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .harbor_posture import HarborPosture
    from .image_posture import ImagePosture
    from .org_posture import OrgPosture
    from .scan_pipeline_health import ScanPipelineHealth
    from .workload_row import WorkloadRow


@dataclasses.dataclass(kw_only=True)
class OrganizationWorkloadView(BaseModel):
    """The `OrganizationWorkloadView` object."""

    harbors: list[HarborPosture]
    """Per-harbor rollup within this view, so a console harbor page doesn't
    need a second round trip — computed from `workloads` above, not a
    separate query."""

    pipeline: ScanPipelineHealth

    posture: OrgPosture

    scanned_within_schedule_pct: float
    """Org/bucket-scoped: `%` of THIS view's own distinct digests currently
    `Fresh` under the org's effective interval (mirrors the platform-wide
    `WorkloadSecurityTiles::scanned_within_schedule_pct`, narrowed to this
    view)."""

    stale: list[ImagePosture]
    """This view's own stale images (narrowed from the platform-wide
    `WorkloadSecurityOverview.stale`), worst-first."""

    workloads: list[WorkloadRow]
