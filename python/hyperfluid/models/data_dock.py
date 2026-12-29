# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .data_dock_kind import DataDockKind
    from .data_dock_status import DataDockStatus
    from .trino_metadata import TrinoMetadata


@dataclasses.dataclass(kw_only=True)
class DataDock(BaseModel):
    """The `DataDock` object."""

    description: str

    harbor_id: UUID

    host: str

    id: UUID

    kind: DataDockKind

    name: str

    port: int
    """Port of the data dock."""

    refresh_interval: int

    service_account_id: str

    service_account_secret: str

    slug: str

    status: DataDockStatus

    token_issuer_endpoint: str
    """token issuer endpoint is the url to get
    the token related to the service account"""

    catalog: TrinoMetadata | None = None

    internal_host: str | None = None
    """internal_host and internal_port composes the address to reach the data dock from inside the cluster.
    This is mainly used for introspection"""

    internal_port: int | None = None

    maintenance_identity_subject: str | None = None
    """JWT `sub` of the dock's maintenance service account — the identity
    Iceberg table maintenance authenticates as, and nothing else does."""

    opa_uri: str | None = None

    operator_identity_subject: str | None = None
    """JWT `sub` of the dock's `<dock>-trino-oauth-sa`, written by the platform."""

    refreshed_at: datetime | None = None
