# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EnableSqlEngineResponse(BaseModel):
    """Response for `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`.

    Returned immediately after the CRDs are applied; the operator reconciles
    asynchronously. `catalog_name` is `null` when `seed_demo_catalog` was
    `false`."""

    data_dock_slug: str
    """Slug of the DataDock CRD that was created."""

    catalog_name: str | None = None
    """Name of the Iceberg catalog CRD that was created, or `null` when
    `seed_demo_catalog` was `false`."""
