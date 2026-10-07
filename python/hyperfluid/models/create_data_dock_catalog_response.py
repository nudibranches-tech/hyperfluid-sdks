# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateDataDockCatalogResponse(BaseModel):
    """Response for `POST /api/v1/data-docks/{data_dock_id}/catalogs`.

    Returned immediately after the `TrinoCatalog` CRD is applied."""

    catalog_name: str
    """Name of the `TrinoCatalog` CR that was created."""

    data_dock_slug: str
    """Slug of the DataDock that owns the catalog."""
