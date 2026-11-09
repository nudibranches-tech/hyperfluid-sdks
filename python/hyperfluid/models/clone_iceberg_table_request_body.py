# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CloneIcebergTableRequestBody(BaseModel):
    """The `CloneIcebergTableRequestBody` object."""

    source_schema_name: str

    source_table_name: str

    target_schema_name: str

    target_table_name: str


class CloneIcebergTableRequestBodyParam(t.TypedDict):
    """The JSON of :class:`CloneIcebergTableRequestBody` as a dict, keyed by its JSON names: methods take either."""

    source_schema_name: str

    source_table_name: str

    target_schema_name: str

    target_table_name: str
