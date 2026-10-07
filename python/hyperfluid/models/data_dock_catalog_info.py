# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DataDockCatalogInfo(BaseModel):
    """CRD status summary for a single `TrinoCatalog`, as returned by
    `GET /api/v1/data-docks/{data_dock_id}/catalogs`.

    Carries the connector `kind` and the current operator reconcile `phase`
    that the Trino metadata endpoint (`/catalog`) does not expose, letting the
    SQL Engine Catalogs UI show type + status badges."""

    kind: str
    """Connector kind as a lowercase string (e.g. `"iceberg"`, `"tpch"`).
    Derived from `spec.type` via [`TrinoCatalogType`]'s `Display` impl."""

    name: str
    """Catalog name (`spec.name` on the `TrinoCatalog` CR)."""

    message: str | None = None
    """Human-readable operator message (`status.message`), or `null`."""

    phase: str | None = None
    """Current reconcile phase (`status.phase`), or `null` if the operator
    has not yet written a status (CR just applied, no reconcile yet)."""
