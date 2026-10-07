# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .catalog_exposure_table_entry import CatalogExposureTableEntry
    from .exposure_mode import ExposureMode


@dataclasses.dataclass(kw_only=True)
class CatalogExposureResponse(BaseModel):
    """The `CatalogExposureResponse` object."""

    exposed_tables: int

    exposure_mode: ExposureMode

    tables: list[CatalogExposureTableEntry]
    """Tables known from the last Trino introspection (unfiltered)."""

    total_tables: int
