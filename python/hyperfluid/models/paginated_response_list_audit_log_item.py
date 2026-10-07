# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .paginated_response_list_audit_log_item_data_item import (
        PaginatedResponseListAuditLogItemDataItem,
    )
    from .pagination_meta import PaginationMeta


@dataclasses.dataclass(kw_only=True)
class PaginatedResponseListAuditLogItem(BaseModel):
    """The `PaginatedResponse_ListAuditLogItem` object."""

    data: list[PaginatedResponseListAuditLogItemDataItem]

    meta: PaginationMeta
