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

    query_id: UUID | None | Unset = UNSET
    """Id for the run's history entry, chosen by the caller so it can cancel
    the run while it executes. Generated server-side when absent."""

    timeout_seconds: int | None | Unset = UNSET
    """Seconds before the statement is cancelled. Must sit inside the range
    `GET /api/v1/harbors/{harbor_id}/tiny-query/limits` returns; omitted,
    the server default applies."""
