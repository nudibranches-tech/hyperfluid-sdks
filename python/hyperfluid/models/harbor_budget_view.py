# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .harbor_budget_cell import HarborBudgetCell
    from .harbor_storage_budget import HarborStorageBudget


@dataclasses.dataclass(kw_only=True)
class HarborBudgetView(BaseModel):
    """A harbor's budget with its usage."""

    budget: HarborStorageBudget

    cells: list[HarborBudgetCell]

    harbor_id: UUID

    harbor_slug: str
