# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .permission_level import PermissionLevel, PermissionLevelLiteral


@dataclasses.dataclass(kw_only=True)
class CreateAirflowConnectionRequest(BaseModel):
    """The `CreateAirflowConnectionRequest` object."""

    conn_id: str

    bucket_ref: str | None | Unset = UNSET
    """Name of the `HFBucket` to connect to, for a bucket connection."""

    catalog: str | None | Unset = UNSET
    """The Trino catalog every session on the connection opens against.
    REQUIRED with `trino_ref`, and refused with either other target.

    The session **default** for unqualified table names, and not a scope:
    OPA decides every statement against the catalog of the table being
    touched, so a DAG that writes `other_catalog.schema.table` in full
    reaches it, bounded by the grants the environment's service account
    already holds. Two connections on one dock naming different catalogs
    therefore carry identical authority — this field is ergonomics, not
    isolation.

    Required rather than defaulted because `TrinoHook` falls back to
    `catalog="hive"`, which exists on no Hyperfluid dock: a row without one
    aims every query at something that is not there. The platform cannot
    pick for the user either — a dock carries as many catalogs as the harbor
    has data containers.

    The charset is the CRD's own (`^[A-Za-z0-9_-]{1,63}$`) because the value
    leaves as the `X-Trino-Catalog` header, and it is answered here with a
    `400` rather than deferred to the Kubernetes API server: a `catalog`
    the CEL rule refuses — `hive.default`, say, which is what a caller
    reaching for `catalog.schema` writes first — comes back as a field
    error naming the rule instead of an opaque failure."""

    managed_postgresql_ref: str | None | Unset = UNSET
    """Name of the `ManagedPostgreSQL` to connect to, for a Postgres
    connection. Exactly one of this, `bucket_ref` and `trino_ref` is given,
    and which one it is decides the connection's type."""

    permission_level: PermissionLevel | PermissionLevelLiteral | None | Unset = UNSET

    trino_ref: str | None | Unset = UNSET
    """Name of the Trino `DataDock` to connect to, for a Trino connection.
    Requires `catalog` beside it."""


class _CreateAirflowConnectionRequestParamRequired(t.TypedDict):
    conn_id: str


class CreateAirflowConnectionRequestParam(
    _CreateAirflowConnectionRequestParamRequired, total=False
):
    """The JSON of :class:`CreateAirflowConnectionRequest` as a dict, keyed by its JSON names: methods take either."""

    bucket_ref: str | None
    """Name of the `HFBucket` to connect to, for a bucket connection."""

    catalog: str | None
    """The Trino catalog every session on the connection opens against.
    REQUIRED with `trino_ref`, and refused with either other target.

    The session **default** for unqualified table names, and not a scope:
    OPA decides every statement against the catalog of the table being
    touched, so a DAG that writes `other_catalog.schema.table` in full
    reaches it, bounded by the grants the environment's service account
    already holds. Two connections on one dock naming different catalogs
    therefore carry identical authority — this field is ergonomics, not
    isolation.

    Required rather than defaulted because `TrinoHook` falls back to
    `catalog="hive"`, which exists on no Hyperfluid dock: a row without one
    aims every query at something that is not there. The platform cannot
    pick for the user either — a dock carries as many catalogs as the harbor
    has data containers.

    The charset is the CRD's own (`^[A-Za-z0-9_-]{1,63}$`) because the value
    leaves as the `X-Trino-Catalog` header, and it is answered here with a
    `400` rather than deferred to the Kubernetes API server: a `catalog`
    the CEL rule refuses — `hive.default`, say, which is what a caller
    reaching for `catalog.schema` writes first — comes back as a field
    error naming the rule instead of an opaque failure."""

    managed_postgresql_ref: str | None
    """Name of the `ManagedPostgreSQL` to connect to, for a Postgres
    connection. Exactly one of this, `bucket_ref` and `trino_ref` is given,
    and which one it is decides the connection's type."""

    permission_level: PermissionLevel | PermissionLevelLiteral | None

    trino_ref: str | None
    """Name of the Trino `DataDock` to connect to, for a Trino connection.
    Requires `catalog` beside it."""
