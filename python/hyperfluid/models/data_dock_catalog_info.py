# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .workload_egress import WorkloadEgress
    from .workload_egress_status import WorkloadEgressStatus


@dataclasses.dataclass(kw_only=True)
class DataDockCatalogInfo(BaseModel):
    """Status of one catalog, as returned by `GET /api/v1/data-docks/{data_dock_id}/catalogs`."""

    kind: str
    """Connector kind as a lowercase string (e.g. `"iceberg"`, `"tpch"`).
    Derived from `spec.type` via `TrinoCatalogType`'s `Display` impl."""

    name: str
    """Catalog name."""

    egress: WorkloadEgress | None = None

    egress_status: WorkloadEgressStatus | None = None

    message: str | None = None
    """Human-readable operator message (`status.message`), or `null`."""

    phase: str | None = None
    """Current phase of the catalog, or `null` when the platform has not reported one yet."""
