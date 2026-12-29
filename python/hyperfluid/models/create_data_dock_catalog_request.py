# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .data_dock_catalog_kind import DataDockCatalogKind, DataDockCatalogKindLiteral
    from .workload_egress import WorkloadEgress, WorkloadEgressParam


@dataclasses.dataclass(kw_only=True)
class CreateDataDockCatalogRequest(BaseModel):
    """Request body for `POST /api/v1/data-docks/{data_dock_id}/catalogs`."""

    kind: DataDockCatalogKind | DataDockCatalogKindLiteral

    name: str
    """Catalog name, an RFC1123 DNS label: lowercase alphanumeric + hyphens, no
    leading/trailing hyphens, ≤ 63 characters."""

    bucket_name: str | None | Unset = UNSET
    """`HFBucket` name that backs the Iceberg warehouse. Required when
    `kind = Iceberg`; ignored for all other kinds."""

    connection_secret_name: str | None | Unset = UNSET
    """Organization secret holding the JSON credential bundle for a catalog
    pointing at an **external** system. Required for every connector kind
    the registry has a descriptor for, unless the kind is `Postgresql` and
    `managed_postgresql_user_id` is given instead."""

    egress: WorkloadEgress | WorkloadEgressParam | None | Unset = UNSET

    managed_postgresql_user_id: UUID | None | Unset = UNSET
    """Managed PostgreSQL user whose credentials back the catalog. Valid
    **only** when `kind = Postgresql`, where it is one of the two accepted
    credential sources (the other being `connection_secret_name`); passing
    it for any other kind is a 400 rather than being ignored, so a
    mistargeted request fails loudly instead of silently producing an
    unconfigured catalog."""

    scaffold_medallion_schemas: bool | None = None
    """Create the `bronze`, `silver` and `gold` medallion schemas once the
    catalog is Ready (`false` when absent). Iceberg only: `true` for any
    other kind is a 400."""


class _CreateDataDockCatalogRequestParamRequired(t.TypedDict):
    kind: DataDockCatalogKind | DataDockCatalogKindLiteral

    name: str
    """Catalog name, an RFC1123 DNS label: lowercase alphanumeric + hyphens, no
    leading/trailing hyphens, ≤ 63 characters."""


class CreateDataDockCatalogRequestParam(
    _CreateDataDockCatalogRequestParamRequired, total=False
):
    """The JSON of :class:`CreateDataDockCatalogRequest` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str | None
    """`HFBucket` name that backs the Iceberg warehouse. Required when
    `kind = Iceberg`; ignored for all other kinds."""

    connection_secret_name: str | None
    """Organization secret holding the JSON credential bundle for a catalog
    pointing at an **external** system. Required for every connector kind
    the registry has a descriptor for, unless the kind is `Postgresql` and
    `managed_postgresql_user_id` is given instead."""

    egress: WorkloadEgress | WorkloadEgressParam | None

    managed_postgresql_user_id: UUID | None
    """Managed PostgreSQL user whose credentials back the catalog. Valid
    **only** when `kind = Postgresql`, where it is one of the two accepted
    credential sources (the other being `connection_secret_name`); passing
    it for any other kind is a 400 rather than being ignored, so a
    mistargeted request fails loudly instead of silently producing an
    unconfigured catalog."""

    scaffold_medallion_schemas: bool
    """Create the `bronze`, `silver` and `gold` medallion schemas once the
    catalog is Ready (`false` when absent). Iceberg only: `true` for any
    other kind is a 400."""
