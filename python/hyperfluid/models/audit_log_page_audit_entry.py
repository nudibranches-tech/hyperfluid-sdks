# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .audit_log_page_audit_entry_data_item import AuditLogPageAuditEntryDataItem


@dataclasses.dataclass(kw_only=True)
class AuditLogPageAuditEntry(BaseModel):
    """One keyset-paged slice of an audit read. No total: counting needs a second full scan, so a
    reader pages forward by `next_cursor` until `has_more` is false."""

    data: list[AuditLogPageAuditEntryDataItem]

    has_more: bool

    window_start: datetime
    """Earliest instant the read covered: the caller's `from`, or the default window's start.
    Rows older than this were not searched."""

    next_cursor: str | None = None
    """Pass back as `cursor` for the next page; `None` on the last page."""
