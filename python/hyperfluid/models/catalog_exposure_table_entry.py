# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CatalogExposureTableEntry(BaseModel):
    """One table of the catalog as seen by the curation page: present in the
    introspected Trino metadata, flagged with its current Bifrost visibility."""

    column_count: int

    exposed: bool

    schema_name: str

    table_name: str
