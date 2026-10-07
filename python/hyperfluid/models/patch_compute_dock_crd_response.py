# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PatchComputeDockCrdResponse(BaseModel):
    """The `PatchComputeDockCrdResponse` object."""

    orphaned_partitions: list[str]
    """Partition names this patch dropped from `spec.slurm.partitions` that
    are STILL RUNNING nodes (and still billing): a `partitions` full
    replace only stops the operator from referencing a name going
    forward, it does not delete the NodeSet. The operator prunes the
    orphaned NodeSet on its own reconcile schedule; a name here stops
    appearing once that teardown lands (a subsequent `GET` also drops it
    from the live `partitions` status). Always empty when this patch left
    `partitions` untouched."""
