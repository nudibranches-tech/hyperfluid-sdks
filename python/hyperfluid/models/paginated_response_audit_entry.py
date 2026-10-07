# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .paginated_response_audit_entry_data_item import (
        PaginatedResponseAuditEntryDataItem,
    )
    from .pagination_meta import PaginationMeta


@dataclasses.dataclass(kw_only=True)
class PaginatedResponseAuditEntry(BaseModel):
    """The `PaginatedResponse_AuditEntry` object."""

    data: list[PaginatedResponseAuditEntryDataItem]

    meta: PaginationMeta
