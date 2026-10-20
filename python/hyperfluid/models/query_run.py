# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .query_result import QueryResult
    from .query_run_error import QueryRunError
    from .query_run_status import QueryRunStatus


@dataclasses.dataclass(kw_only=True)
class QueryRun(BaseModel):
    """The `QueryRun` object."""

    query_id: UUID

    status: QueryRunStatus

    error: QueryRunError | None = None

    result: QueryResult | None = None

    timeout_seconds: int | None = None
    """The timeout the run executes with, in seconds. Absent when this
    console instance no longer tracks the run."""
