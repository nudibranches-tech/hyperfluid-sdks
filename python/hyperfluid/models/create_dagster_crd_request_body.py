# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .node_tier import NodeTier


@dataclasses.dataclass(kw_only=True)
class CreateDagsterCrdRequestBody(BaseModel):
    """The `CreateDagsterCrdRequestBody` object."""

    name: str
    """Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen."""

    code_location_image: str | None | Unset = UNSET
    """Image of the user-code (code location) gRPC server. When omitted, the
    operator-default image is used."""

    compute_log_bucket: str | None | Unset = UNSET
    """Name of an existing object-storage bucket for Dagster compute logs."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only, not stored in the CRD)."""

    node_tier: NodeTier | None = None

    postgres_ref: str | None | Unset = UNSET
    """Name of an existing `ManagedPostgreSQL` (in the Harbor namespace) to host
    Dagster's run/event/schedule storage. When omitted, the operator
    provisions a dedicated `ManagedPostgreSQL`."""

    sleep_mode: bool | None = None
    """Sleep mode: scale webserver + daemon to 0 (schedules stop firing)."""

    tags: list[str] | None = None
    """User-defined tags (DB-only, not stored in the CRD)."""

    webserver_replicas: int | None = None
    """Number of Dagster webserver replicas (0-10)."""
