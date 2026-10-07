# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .scan_state import ScanState
    from .workload_kind import WorkloadKind


@dataclasses.dataclass(kw_only=True)
class MapBadge(BaseModel):
    """The `MapBadge` object."""

    critical: int

    exposed: bool

    fixable: int

    fixable_high: int
    """`FixableCounts.high` — fixable findings that are specifically
    HIGH-severity, mirroring how `high` above is "high-severity,
    fixable or not" and `fixable` above is "fixable, any severity". Lets
    the map badge show "N fixable highs" without deriving it client-side."""

    high: int

    kind: WorkloadKind

    name: str

    scan_state: ScanState

    severity_max: str | None = None
