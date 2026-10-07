# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CloneIcebergTableRequestBody(BaseModel):
    """The `CloneIcebergTableRequestBody` object."""

    source_schema_name: str

    source_table_name: str

    target_schema_name: str

    target_table_name: str
