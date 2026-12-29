# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class EnableSqlEngineRequest(BaseModel):
    """Request body for `POST /api/v1/harbors/{harbor_id}/sql-engine/enable`."""

    name: str
    """Display name for the Trino cluster."""

    slug: str
    """K8s-safe slug (lowercase alphanumeric + hyphens)."""

    bucket_name: str | None | Unset = UNSET
    """Name of the HFBucket to create/reuse for the Iceberg warehouse
    (only used when `seed_demo_catalog = true`). Defaults to the
    environment's own `"<environment slug>-demo-iceberg"`, under the
    organization prefix on an `s3` zone."""

    catalog_name: str | None = None
    """Name of the Iceberg catalog to create (only used when
    `seed_demo_catalog = true`). Defaults to `"demo_iceberg"`."""

    expose_to_internet: bool | None | Unset = UNSET
    """Whether the new cluster's Trino endpoint is reachable from the internet.
    Absent takes the platform default (exposed); `false` creates it private."""

    seed_demo_catalog: bool | None = None
    """When true, also creates a demo HFBucket and an Iceberg TrinoCatalog
    with medallion scaffold enabled. Both are idempotent (409 = already
    exists is treated as success). Defaults to false."""

    volume_backend: str | None | Unset = UNSET
    """Volume backend (a `VolumeBackend` id, from `GET
    /organizations/{id}/volume-backends?product=Trino`) the cluster's Trino volume sits on.
    Absent, the platform chooses the default. `403` when the backend is not granted to the
    environment, `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume."""

    worker_replicas: int | None = None
    """Number of Trino worker replicas. Clamped to ≥1. Defaults to 2."""


class _EnableSqlEngineRequestParamRequired(t.TypedDict):
    name: str
    """Display name for the Trino cluster."""

    slug: str
    """K8s-safe slug (lowercase alphanumeric + hyphens)."""


class EnableSqlEngineRequestParam(_EnableSqlEngineRequestParamRequired, total=False):
    """The JSON of :class:`EnableSqlEngineRequest` as a dict, keyed by its JSON names: methods take either."""

    bucket_name: str | None
    """Name of the HFBucket to create/reuse for the Iceberg warehouse
    (only used when `seed_demo_catalog = true`). Defaults to the
    environment's own `"<environment slug>-demo-iceberg"`, under the
    organization prefix on an `s3` zone."""

    catalog_name: str
    """Name of the Iceberg catalog to create (only used when
    `seed_demo_catalog = true`). Defaults to `"demo_iceberg"`."""

    expose_to_internet: bool | None
    """Whether the new cluster's Trino endpoint is reachable from the internet.
    Absent takes the platform default (exposed); `false` creates it private."""

    seed_demo_catalog: bool
    """When true, also creates a demo HFBucket and an Iceberg TrinoCatalog
    with medallion scaffold enabled. Both are idempotent (409 = already
    exists is treated as success). Defaults to false."""

    volume_backend: str | None
    """Volume backend (a `VolumeBackend` id, from `GET
    /organizations/{id}/volume-backends?product=Trino`) the cluster's Trino volume sits on.
    Absent, the platform chooses the default. `403` when the backend is not granted to the
    environment, `422` when it is not ready or cannot serve a `ReadWriteOnce` filesystem volume."""

    worker_replicas: int
    """Number of Trino worker replicas. Clamped to ≥1. Defaults to 2."""
