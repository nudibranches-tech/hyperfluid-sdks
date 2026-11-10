# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .cve_policy_preset import CvePolicyPreset


@dataclasses.dataclass(kw_only=True)
class CvePlatformPolicy(BaseModel):
    """Platform-wide switches (cockpit)."""

    enforcement_enabled: bool
    """Off: every rule acts at most as `warn` (global dry run)."""

    internal_registry_requires_scan: bool
    """"No run without scan" for images of a Hyperfluid registry."""

    max_enforcements_per_hour: int
    """Circuit breaker: quarantines applied in the last hour beyond this are
    suppressed and the platform is alerted."""

    preset: CvePolicyPreset

    updated_at: datetime | None = None

    updated_by: str | None = None
