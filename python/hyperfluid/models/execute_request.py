# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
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

    read_only: bool | None = None
    """Refuse the statement with a 400 unless it only reads (`SELECT`, `WITH`,
    `VALUES`, `TABLE`, `SHOW`, `DESCRIBE`, `EXPLAIN`). Nothing runs then."""

    timeout_seconds: int | None | Unset = UNSET
    """Seconds before the statement is cancelled. Must sit inside the range
    `GET /api/v1/harbors/{harbor_id}/tiny-query/limits` returns; omitted,
    the server default applies."""


class _ExecuteRequestParamRequired(t.TypedDict):
    data_dock_id: UUID

    sql: str


class ExecuteRequestParam(_ExecuteRequestParamRequired, total=False):
    """The JSON of :class:`ExecuteRequest` as a dict, keyed by its JSON names: methods take either."""

    limit: int | None

    query_id: UUID | None
    """Id for the run's history entry, chosen by the caller so it can cancel
    the run while it executes. Generated server-side when absent."""

    read_only: bool
    """Refuse the statement with a 400 unless it only reads (`SELECT`, `WITH`,
    `VALUES`, `TABLE`, `SHOW`, `DESCRIBE`, `EXPLAIN`). Nothing runs then."""

    timeout_seconds: int | None
    """Seconds before the statement is cancelled. Must sit inside the range
    `GET /api/v1/harbors/{harbor_id}/tiny-query/limits` returns; omitted,
    the server default applies."""
