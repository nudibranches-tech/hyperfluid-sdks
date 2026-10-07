# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerResourcesDto(BaseModel):
    """What a flavor resolves to on the pod, as the operator renders it —
    request = limit on each container, and the data-root PVC size."""

    dind_cpu: str

    dind_memory: str

    disk: str
    """Docker data root (the Block-mode OCI store PVC)."""

    runner_cpu: str

    runner_memory: str
