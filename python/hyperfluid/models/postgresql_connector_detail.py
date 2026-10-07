# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PostgresqlConnectorDetail(BaseModel):
    """Detail view of a PostgreSQL connector with the linked DBaaS context
    resolved (cluster + user), as served to the catalog detail page."""

    data_dock_id: UUID

    id: UUID

    name: str

    secret_name: str

    cluster_id: UUID | None = None

    cluster_name: str | None = None

    managed_postgresql_user_id: UUID | None = None

    permission_level: str | None = None
    """Permission level of the linked user (always `viewer` for non-legacy rows)."""

    username: str | None = None
    """Username of the linked managed PostgreSQL user."""
