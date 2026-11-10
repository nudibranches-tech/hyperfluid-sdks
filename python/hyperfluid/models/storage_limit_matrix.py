# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .harbor_budget_view import HarborBudgetView
    from .storage_limit_cell import StorageLimitCell
    from .volume_product import VolumeProduct


@dataclasses.dataclass(kw_only=True)
class StorageLimitMatrix(BaseModel):
    """The matrix of one organization."""

    backends: list[str]
    """Every backend a row is shown for, in order: the cluster's backends,
    then any other backend a limit or a volume names."""

    cells: list[StorageLimitCell]

    harbors: list[HarborBudgetView]
    """One entry per budgeted harbor."""

    organization_id: UUID

    products: list[VolumeProduct]
    """The products counted in storage limits."""

    unplaced_gib: int
    """GiB of volumes whose backend is not resolved yet (a legacy class, or a
    row the operator has not registered). They count in every level that
    names no backend."""
