# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class IcebergTableMetadata(BaseModel):
    """Iceberg table metadata stored in Hyperfluid"""

    created_at: datetime

    creator_id: UUID

    ddl_statement: str

    id: UUID

    schema_id: UUID

    table_name: str

    updated_at: datetime
