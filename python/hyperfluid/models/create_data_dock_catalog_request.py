# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .data_dock_catalog_kind import DataDockCatalogKind, DataDockCatalogKindLiteral


@dataclasses.dataclass(kw_only=True)
class CreateDataDockCatalogRequest(BaseModel):
    """Request body for `POST /api/v1/data-docks/{data_dock_id}/catalogs`.

    Declaratively applies a `TrinoCatalog` CRD in the dock namespace. Returns
    immediately with 201; the operator reconciles asynchronously.
    `wait_for_trino_catalog_ready` is **never** called."""

    kind: DataDockCatalogKind | DataDockCatalogKindLiteral

    name: str
    """Catalog name — becomes both `metadata.name` and `spec.name` on the
    `TrinoCatalog` CR. Must be a K8s RFC1123 DNS label: lowercase
    alphanumeric + hyphens, no leading/trailing hyphens, ≤ 63 characters."""

    bucket_name: str | None | Unset = UNSET
    """`HFBucket` name that backs the Iceberg warehouse. Required when
    `kind = Iceberg`; ignored for all other kinds."""

    connection_secret_name: str | None | Unset = UNSET
    """Organization secret holding the JSON credential bundle for a catalog
    pointing at an **external** system. Required for every connector kind
    the registry has a descriptor for, unless the kind is `Postgresql` and
    `managed_postgresql_user_id` is given instead.

    One field for all 29 external connectors of epic #3559, rather than one
    optional field per connector: the bundle's *shape* is per-connector and
    lives in the registry
    (`GET /api/v1/organizations/{id}/trino/connectors`), not in this DTO.

    The console reads the secret once, here, only to validate it against
    that descriptor — so an unusable bundle is a 400 naming the field
    rather than a `Terminal` condition the user discovers minutes later.
    The value is never stored on the CR; the operator re-resolves it,
    org-scoped, at every reconcile."""

    managed_postgresql_user_id: UUID | None | Unset = UNSET
    """Managed PostgreSQL user whose credentials back the catalog. Valid
    **only** when `kind = Postgresql`, where it is one of the two accepted
    credential sources (the other being `connection_secret_name`); passing
    it for any other kind is a 400 rather than being ignored, so a
    mistargeted request fails loudly instead of silently producing an
    unconfigured catalog.

    Must be a read-only (`viewer`) user of a DBaaS cluster in the same
    organization, already synced on the cluster
    (`observed_permission_level = viewer`) — the console derives the
    connection secret from the user's CRD status, so arbitrary secrets
    can't be linked. Mirrors
    `CreatePostgresqlDataContainerRequestBody::managed_postgresql_user_id`."""

    scaffold_medallion_schemas: bool | None = None
    """Create the `bronze`, `silver` and `gold` medallion schemas once the
    catalog is Ready (`false` when absent). Iceberg only: `true` for any
    other kind is a 400."""


class _CreateDataDockCatalogRequestParamRequired(t.TypedDict):
    kind: DataDockCatalogKind | DataDockCatalogKindLiteral

    name: str
    """Catalog name — becomes both `metadata.name` and `spec.name` on the
    `TrinoCatalog` CR. Must be a K8s RFC1123 DNS label: lowercase
    alphanumeric + hyphens, no leading/trailing hyphens, ≤ 63 characters."""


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
    `managed_postgresql_user_id` is given instead.

    One field for all 29 external connectors of epic #3559, rather than one
    optional field per connector: the bundle's *shape* is per-connector and
    lives in the registry
    (`GET /api/v1/organizations/{id}/trino/connectors`), not in this DTO.

    The console reads the secret once, here, only to validate it against
    that descriptor — so an unusable bundle is a 400 naming the field
    rather than a `Terminal` condition the user discovers minutes later.
    The value is never stored on the CR; the operator re-resolves it,
    org-scoped, at every reconcile."""

    managed_postgresql_user_id: UUID | None
    """Managed PostgreSQL user whose credentials back the catalog. Valid
    **only** when `kind = Postgresql`, where it is one of the two accepted
    credential sources (the other being `connection_secret_name`); passing
    it for any other kind is a 400 rather than being ignored, so a
    mistargeted request fails loudly instead of silently producing an
    unconfigured catalog.

    Must be a read-only (`viewer`) user of a DBaaS cluster in the same
    organization, already synced on the cluster
    (`observed_permission_level = viewer`) — the console derives the
    connection secret from the user's CRD status, so arbitrary secrets
    can't be linked. Mirrors
    `CreatePostgresqlDataContainerRequestBody::managed_postgresql_user_id`."""

    scaffold_medallion_schemas: bool
    """Create the `bronze`, `silver` and `gold` medallion schemas once the
    catalog is Ready (`false` when absent). Iceberg only: `true` for any
    other kind is a 400."""
