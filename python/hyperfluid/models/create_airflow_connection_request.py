# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .airflow_connection_permission_level import (
        AirflowConnectionPermissionLevel,
        AirflowConnectionPermissionLevelLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class CreateAirflowConnectionRequest(BaseModel):
    """The `CreateAirflowConnectionRequest` object."""

    conn_id: str

    bucket_ref: str | None | Unset = UNSET
    """Name of the `HFBucket` to connect to, for a bucket connection."""

    catalog: str | None | Unset = UNSET
    """The Trino catalog every session on the connection opens against.
    REQUIRED with `trino_ref`, and refused with either other target."""

    managed_postgresql_ref: str | None | Unset = UNSET
    """Name of the `ManagedPostgreSQL` to connect to, for a Postgres
    connection. Exactly one of this, `bucket_ref` and `trino_ref` is given,
    and which one it is decides the connection's type."""

    permission_level: (
        AirflowConnectionPermissionLevel
        | AirflowConnectionPermissionLevelLiteral
        | None
        | Unset
    ) = UNSET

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
    REQUIRED with `trino_ref`, and refused with either other target."""

    managed_postgresql_ref: str | None
    """Name of the `ManagedPostgreSQL` to connect to, for a Postgres
    connection. Exactly one of this, `bucket_ref` and `trino_ref` is given,
    and which one it is decides the connection's type."""

    permission_level: (
        AirflowConnectionPermissionLevel
        | AirflowConnectionPermissionLevelLiteral
        | None
    )

    trino_ref: str | None
    """Name of the Trino `DataDock` to connect to, for a Trino connection.
    Requires `catalog` beside it."""
