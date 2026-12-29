# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .trino_query_completed_log import TrinoQueryCompletedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventTrinoQueryCompletedVariant(BaseModel):
    """A Trino query completed: its SQL and its outcome."""

    data: TrinoQueryCompletedLog

    type: t.Literal["trino_query_completed"] = "trino_query_completed"
