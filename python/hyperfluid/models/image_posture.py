# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .fixable_counts import FixableCounts
    from .org_ref import OrgRef
    from .scan_state import ScanState
    from .vulnerability_counts import VulnerabilityCounts


@dataclasses.dataclass(kw_only=True)
class ImagePosture(BaseModel):
    """One digest's cross-workload posture, the `top_images`/`stale` row shape."""

    counts: VulnerabilityCounts

    digest: str

    fixable: FixableCounts

    image_ref: str

    organizations: list[OrgRef]

    scan_state: ScanState

    workloads: int

    scanned_at: datetime | None = None

    severity_max: str | None = None
