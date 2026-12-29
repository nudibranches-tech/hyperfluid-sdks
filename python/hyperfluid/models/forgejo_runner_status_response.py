# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class ForgejoRunnerStatusResponse(BaseModel):
    """Lifecycle status of the Forgejo runner, derived from `ForgejoRunnerStatus`."""

    registered: bool
    """Whether the runner has successfully registered with its Forgejo instance."""

    egress: WorkloadEgressStatus | None = None

    message: str | None = None
    """Human-readable status message (last error or transition reason)."""

    observed_pod: str | None = None
    """Name of the Pod currently managed by the platform.  `null` before the
    Pod is created or after it is deleted."""

    phase: str | None = None
    """Current lifecycle phase string (`"Pending"`, `"Provisioning"`, `"Registering"`, `"Running"`,
    `"Failed"`). `null` until the platform has reported it."""
