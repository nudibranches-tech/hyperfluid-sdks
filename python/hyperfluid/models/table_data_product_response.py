# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .table_column_response import TableColumnResponse


@dataclasses.dataclass(kw_only=True)
class TableDataProductResponse(BaseModel):
    """The `TableDataProductResponse` object."""

    catalog_name: str

    column_count: int

    columns: list[TableColumnResponse]

    data_dock_host: str

    data_dock_id: str

    data_dock_name: str

    data_dock_port: int

    data_dock_type: str

    id: str

    schema_name: str

    status: str

    table_name: str

    last_refreshed: datetime | None = None
