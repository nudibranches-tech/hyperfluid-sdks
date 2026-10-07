# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trino_query_completed_log import TrinoQueryCompletedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventTrinoQueryCompletedVariant(BaseModel):
    """A Trino query completed — the SQL + outcome trace root beyond OPA
    (ADR-0040 roadmap item 4), from the coordinator's built-in HTTP event
    listener."""

    data: TrinoQueryCompletedLog

    type: t.Literal["trino_query_completed"] = "trino_query_completed"
