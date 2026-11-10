# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .harbor_storage_budget import HarborStorageBudget


@dataclasses.dataclass(kw_only=True)
class HarborBudgetResponse(BaseModel):
    """A harbor's storage budget."""

    budget: HarborStorageBudget

    harbor_id: UUID

    harbor_slug: str
    """The environment's slug."""

    updated_at: datetime

    updated_by: str
    """Who wrote the budget last (`user:<id>` or `serviceaccount:<id>`)."""
