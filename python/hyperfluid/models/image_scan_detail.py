# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .finding import Finding
    from .fixable_counts import FixableCounts
    from .scan_state import ScanState
    from .scan_status import ScanStatus
    from .vulnerability_counts import VulnerabilityCounts
    from .workload_ref import WorkloadRef
    from .workload_scan_trigger import WorkloadScanTrigger


@dataclasses.dataclass(kw_only=True)
class ImageScanDetail(BaseModel):
    """One digest's detail, as embedded in a `WorkloadDetail` or returned
    standalone from `GET /images/{digest}`."""

    counts: VulnerabilityCounts

    digest: str

    findings_truncated: bool

    fixable: FixableCounts

    image_ref: str

    running_in: list[WorkloadRef]

    scan_state: ScanState

    status: ScanStatus

    trigger: WorkloadScanTrigger

    cvss_max: float | None = None
    """Highest CVSS score among the stored findings."""

    error: str | None = None

    findings: list[Finding] | None = None

    scanned_at: datetime | None = None

    scanner: str | None = None
    """`trivy` | `grype` — the backend of the last scan (ADR-0055 §4)."""

    scanner_version: str | None = None

    severity_max: str | None = None

    shared_from_registry_scan: bool | None = None

    vuln_db_updated_at: datetime | None = None
