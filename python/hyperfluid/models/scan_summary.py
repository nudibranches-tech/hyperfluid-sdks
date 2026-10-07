# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scan_status import ScanStatus
    from .vulnerability_counts import VulnerabilityCounts


@dataclasses.dataclass(kw_only=True)
class ScanSummary(BaseModel):
    """Lightweight projection for read-views (catalog/tag badges) and list endpoints
    — never carries the full `report` blob."""

    counts: VulnerabilityCounts

    digest: str

    status: ScanStatus

    scanned_at: datetime | None = None

    severity_max: str | None = None
