# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SignalThresholdsDto(BaseModel):
    """One signal's effective thresholds. `*_is_override` tells the UI whether it
    is showing a platform default or the org's own value, so "reset to default"
    can be offered only when it means something."""

    critical_is_override: bool

    critical_pct: int

    signal: str
    """`pvc_disk` | `bucket_quota` | `storage_limit`. `cfs_throttling` never appears here — its
    threshold is fixed platform-wide (see `AlertSignal::is_overridable`)."""

    warning_is_override: bool

    warning_pct: int
