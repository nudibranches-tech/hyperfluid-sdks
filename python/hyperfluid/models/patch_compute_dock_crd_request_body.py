# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .auto_suspend_input import AutoSuspendInput
    from .partition_input import PartitionInput


@dataclasses.dataclass(kw_only=True)
class PatchComputeDockCrdRequestBody(BaseModel):
    """The `PatchComputeDockCrdRequestBody` object."""

    auto_suspend: AutoSuspendInput | None | Unset = UNSET

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in CRD)."""

    enabled: bool | None | Unset = UNSET
    """Suspend (`false`) or resume (`true`) the cluster. `None` leaves it as-is."""

    home_size: str | None | Unset = UNSET
    """Replace the shared `/home` size (K8s `Quantity`). `None` leaves it as-is."""

    partitions: list[PartitionInput] | None | Unset = UNSET
    """Replace the partition set (full replace). `None` leaves it as-is; an
    empty array is rejected — a dock must keep at least one partition.

    Note: dropping a name does NOT delete its NodeSet — the compute nodes
    keep running (and billing) until the operator prunes the now-
    unreferenced NodeSet on its own schedule. The response's
    `orphaned_partitions` lists every name this call dropped so the caller
    never mistakes "removed from spec" for "torn down"."""

    tags: list[str] | None | Unset = UNSET
    """User-defined tags (DB-only, not stored in CRD)."""

    version: str | None | Unset = UNSET
    """Replace the Slinky image tag. `None` leaves it as-is."""
