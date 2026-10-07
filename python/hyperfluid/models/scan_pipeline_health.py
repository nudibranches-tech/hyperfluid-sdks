# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ScanPipelineHealth(BaseModel):
    """The pipeline's own health, independent of any single scan's outcome — see
    [`crate::hf_console::domain::workload_security::risk::pipeline_health`]."""

    broken: bool
    """The pipeline cannot be trusted at all right now (stale inventory, no
    successful scan far past the interval while digests exist, or a
    dangerously outdated vulnerability database) — the UI should show a
    blocking banner, not just a warning badge."""

    degraded: bool
    """Degraded but still trustworthy (elevated failure rate, or a backed-up
    queue) — worth a warning, not a blocking banner."""

    disabled: bool
    """`true` when `workload_security.enabled = false` (chart/config) — the
    feature was deliberately switched off, so `broken`/`degraded` are
    always `false` here too (a disabled feature is not a pipeline
    failure, and the chart-gated vmalert rules key on `broken`/
    `degraded`, so a disabled deployment must not spuriously page)."""

    failed: int

    inflight: int

    reasons: list[str]

    inventory_age_seconds: int | None = None

    oldest_success_age_seconds: int | None = None

    trivy_db_age_hours: int | None = None
