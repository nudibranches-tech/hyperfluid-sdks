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
    about this connection's type."""

    name: str

    permission_level_applies: bool
    """Whether `permission_level` means anything for this connection's type."""

    phase: str

    resolved_permission_level: str
    """The level actually in force: the pin above, or the platform's default
    when there is none."""

    spec_observed: bool
    """`status.observedGeneration == metadata.generation`. Without it a spec
    the platform has not looked at yet and one it has looked at and cannot
    satisfy render identically, and the console cannot tell the user which
    of the two it is looking at."""

    bucket_ref: str | None = None
    """Name of the `HFBucket` a `Bucket` connection targets, and nothing else
    about it."""

    catalog: str | None = None
    """The Trino catalog this connection opens against. Present only for a
    `Trino` connection, where it is always set (it is required for the
    type)."""

    collision_existing_connection_type: str | None = None

    created_at: str | None = None

    id: str | None = None
    """Unique id of this connection. It is not the environment's id."""

    last_connection_test: str | None = None

    last_connection_test_at: str | None = None

    last_drift_check_at: str | None = None

    managed_postgresql_ref: str | None = None

    permission_level: str | None = None
    """The level the user PINNED, absent when they said nothing."""

    source_applied: bool | None = None

    takeover_challenge: UUID | None = None
    """Present only while this exact collision can be explicitly authorized."""

    trino_ref: str | None = None
    """Name of the Trino `DataDock` a `Trino` connection targets, and nothing
    else about it."""

    updated_at: str | None = None
