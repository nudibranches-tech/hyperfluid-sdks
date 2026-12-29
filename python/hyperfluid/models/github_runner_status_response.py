# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class GithubRunnerStatusResponse(BaseModel):
    """Lifecycle status of the pool."""

    current_runners: int
    """Total live runner pods (idle + busy)."""

    failed_runners: int
    """Runners in a failed state."""

    pending_runners: int
    """Runners still starting up."""

    running_runners: int
    """Runners currently executing a job."""

    egress: WorkloadEgressStatus | None = None

    message: str | None = None
    """Human-readable status message (last error or transition reason)."""

    phase: str | None = None
    """`"Pending"`, `"Provisioning"`, `"Running"`, `"Failed"`; `null` until the platform has
    reported it."""

    runner_scale_set_name: str | None = None
    """The scale-set name this pool is registered under with GitHub — the exact value a workflow
    must put in `runs-on:`. Either the pool's `runs_on` or, when that is unset, the name the
    platform derives (it is namespace-scoped, so two harbors of one org can both run a pool
    called `ci`). `null` until the platform has published it."""
