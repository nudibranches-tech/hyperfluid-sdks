# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GithubRunnerStatusResponse(BaseModel):
    """Lifecycle status of the pool, derived from the CR `.status` subresource."""

    current_runners: int
    """Total live runner pods (idle + busy)."""

    failed_runners: int
    """Runners in a failed state."""

    pending_runners: int
    """Runners still starting up."""

    running_runners: int
    """Runners currently executing a job."""

    message: str | None = None
    """Human-readable status message (last error or transition reason)."""

    phase: str | None = None
    """`"Pending"`, `"Provisioning"`, `"Running"`, `"Failed"`; `null` before
    the operator acts on the CR.

    Also `"Terminating"` — not a CR phase, but derived from
    `metadata.deletionTimestamp`: a deleted pool stays listable until the
    operator's finalizer releases, and reporting the phase it had before the
    delete would render it as a healthy pool."""

    runner_scale_set_name: str | None = None
    """The scale-set name this pool is registered under with GitHub — the
    exact value a workflow must put in `runs-on:`. Either the pool's
    `runs_on` or, when that is unset, the name the operator derives (it is
    namespace-scoped, so two harbors of one org can both run a pool called
    `ci`). Published by the operator, so it is `null` until it has
    reconciled the CR."""
