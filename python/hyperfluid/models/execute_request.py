# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ExecuteRequest(BaseModel):
    """The `ExecuteRequest` object."""

    data_dock_id: UUID

    sql: str

    limit: int | None | Unset = UNSET

    timeout_seconds: int | None | Unset = UNSET
