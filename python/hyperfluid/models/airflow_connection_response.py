# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .airflow_connection_condition_response import (
        AirflowConnectionConditionResponse,
    )


@dataclasses.dataclass(kw_only=True)
class AirflowConnectionResponse(BaseModel):
    """The `AirflowConnectionResponse` object."""

    airflow_name: str

    collision: bool

    conditions: list[AirflowConnectionConditionResponse]

    conn_id: str

    connection_type: str

    connectivity_testable: bool
    """Whether Airflow's own `POST /connections/test` can say anything true
    about this connection's type (D8).

    `false` for a bucket connection, permanently and on every environment:
    the AWS provider tests `sts:GetCallerIdentity` and discards the endpoint
    override while doing it, so it would report `Failed` for a bucket a DAG
    reads and writes perfectly well. The reconciler does not ask, which is
    why `last_connection_test` above stays empty — and a console that read
    that emptiness as "never tried" would offer an action that can only
    disappoint. Sourced from `AirflowConnectionType`'s own predicate so the
    rule has one home."""

    name: str

    permission_level_applies: bool
    """Whether `permission_level` means anything for this connection's type
    (D2).

    `false` for a Trino connection, permanently: it carries the
    environment's own service account, whose grants are the customer's to
    assign, so the platform grants the connection no authority for a level
    to scale — the API refuses a level on this type with a `400` and the
    reconciler refuses the spec with `PermissionLevelNotApplicable`. When
    this is `false`, `resolved_permission_level` below describes nothing the
    platform granted and must not be rendered. Sourced from a total match on
    the type, so a fourth type has to answer the question."""

    phase: str

    resolved_permission_level: str
    """The level actually in force: the pin above, or the platform's default
    when there is none.

    Resolved through `PermissionLevel`'s own `Default`, which is the same
    `unwrap_or_default()` both sources apply at reconcile time — a second
    literal here would let the console display one level while the platform
    granted another.

    Only meaningful where the knob applies: read
    `permission_level_applies` above first. For a type the platform grants
    no authority to, this field describes nothing — it is kept non-optional
    because it predates that type and every existing client requires it."""

    spec_observed: bool
    """`status.observedGeneration == metadata.generation`. Without it a spec
    the operator has not looked at yet and one it has looked at and cannot
    satisfy render identically, and the console cannot tell the user which
    of the two it is looking at."""

    bucket_ref: str | None = None
    """Name of the `HFBucket` a `Bucket` connection targets, and nothing else
    about it.

    The endpoint, the access key id and the region of the scoped identity
    behind it are deliberately absent: they are `PlatformS3Identity`
    internals, and the frozen contract §7 keeps host- and login-shaped
    fields out of the projection precisely so that a read of the console API
    can never assemble half a credential."""

    catalog: str | None = None
    """The Trino catalog this connection opens against. Present only for a
    `Trino` connection, where it is always set (it is required for the
    type).

    Projected after reading §7's actual list — "environment UID, ownership
    nonce, collision observation digest, secret references, secret
    IDs/names, host, port, schema, login, password, URI, raw `extra`" — and
    it is none of them. It is not the row's `schema` column either: that is
    Airflow's default-schema field, which the reconciler writes as `None`
    for this type. What it is is the second half of the target the USER
    named, sitting beside `trino_ref` for the same reason §7 admits the
    "target display name": a console that could not read it back could not
    render the edit form for a connection it just created, and would have to
    ask the user to retype the catalog to change the dock."""

    collision_existing_connection_type: str | None = None

    created_at: str | None = None

    id: str | None = None
    """Kubernetes UID of this CR only. It is not the environment UID."""

    last_connection_test: str | None = None

    last_connection_test_at: str | None = None

    last_drift_check_at: str | None = None

    managed_postgresql_ref: str | None = None

    permission_level: str | None = None
    """The level the user PINNED, absent when they said nothing.

    Absent is not "viewer": the two are distinguishable on purpose (the
    platform default is resolved on every reconcile and never written into
    the spec), so the console can say "the platform's default" rather than
    claiming a choice the user never made. What that default currently
    resolves to is `resolved_permission_level` below."""

    source_applied: bool | None = None

    takeover_challenge: UUID | None = None
    """Present only while this exact collision can be explicitly authorized."""

    trino_ref: str | None = None
    """Name of the Trino `DataDock` a `Trino` connection targets, and nothing
    else about it.

    The dock's address is what is missing here, deliberately: it is
    resolved at reconcile time from the dock's own resource, and the frozen
    contract §7 keeps `host`, `port` and `URI` out of this response. The
    name is the whole of what the declaration says, and it is the same
    value a `PATCH` sends back to retarget."""

    updated_at: str | None = None
