# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .list_audit_log_item import ListAuditLogItem


@dataclasses.dataclass(kw_only=True)
class LiveAuditLog(BaseModel):
    """The live tail: raw, per-decision rows not yet compacted into the durable log."""

    data: list[ListAuditLogItem]
    """Newest first, capped by the request `limit`."""

    complete_as_of: datetime | None = None
    """The durable log's watermark; rows start one rollup overlap before it, so the newest few
    minutes of the durable log also appear here. `None` when no rollup has run yet, in which
    case the tail is bounded to the last hour instead."""
