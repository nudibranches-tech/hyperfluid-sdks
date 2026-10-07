# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GpuConsumerView(BaseModel):
    """A GPU consumer on a node. Attribution (workload name, namespace, org) is
    present only when the caller may see it; otherwise `redacted` is `true` and
    the identifying fields are `null` — the UI renders "in use by another
    tenant". The `gpu_count` is always present so allocation totals balance."""

    gpu_count: int
    """GPUs this consumer holds on the node."""

    redacted: bool
    """`true` when this consumer belongs to another tenant and its attribution
    has been redacted."""

    namespace: str | None = None
    """Consumer namespace — `null` when redacted."""

    organization_id: str | None = None
    """Owning organization id — `null` when redacted."""

    owner_kind: str | None = None
    """Owner kind (InferenceService | ModelServing | DevWorkstation |
    Deployment | Pod) — `null` when redacted."""

    owner_name: str | None = None
    """Owner workload name — `null` when redacted."""
