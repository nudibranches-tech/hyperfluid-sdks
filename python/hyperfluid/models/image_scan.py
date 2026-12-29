# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scan_status import ScanStatus
    from .scan_trigger import ScanTrigger
    from .vulnerability_counts import VulnerabilityCounts


@dataclasses.dataclass(kw_only=True)
class ImageScan(BaseModel):
    """A persisted image scan — one row per `(registry_id, digest)`."""

    counts: VulnerabilityCounts

    created_at: datetime

    digest: str

    id: UUID

    registry_id: UUID

    repository: str

    status: ScanStatus

    trigger: ScanTrigger

    updated_at: datetime

    error: str | None = None

    report: t.Any = None
    """Full JSON report of the last scan that succeeded; absent until one does."""

    scanned_at: datetime | None = None

    scanner_version: str | None = None

    severity_max: str | None = None
    """Most severe non-empty bucket as the canonical UPPERCASE token
    (`CRITICAL`/`HIGH`/…); absent when clean or not yet scanned."""
