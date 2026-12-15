# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DataDeletionGate(BaseModel):
    """Who may delete the data of a decommissioned place, and what still stands in the way."""

    blockers: list[str]
    """`data_deleted`, `backup_not_completed: <cluster>`."""

    deleter_team: UUID | None = None
    """The team that deletes: the owner team, alone."""
