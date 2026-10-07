# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ComputeDockCrdPartition(BaseModel):
    """The `ComputeDockCrdPartition` object."""

    cpu: str

    default: bool

    memory: str

    name: str

    node_max: int

    node_min: int

    gpu: int | None = None

    walltime_max: str | None = None
