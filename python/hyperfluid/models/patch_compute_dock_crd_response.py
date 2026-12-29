# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PatchComputeDockCrdResponse(BaseModel):
    """The `PatchComputeDockCrdResponse` object."""

    orphaned_partitions: list[str]
    """Partition names this patch dropped from `spec.slurm.partitions` that are STILL RUNNING nodes
    (and still billing): a `partitions` full replace only stops the platform from referencing a
    name going forward, it does not delete the NodeSet. A name stops appearing once its nodes
    are gone. Always empty when this patch left `partitions` untouched."""
