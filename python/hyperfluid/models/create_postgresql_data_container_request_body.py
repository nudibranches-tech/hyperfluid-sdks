# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreatePostgresqlDataContainerRequestBody(BaseModel):
    """The `CreatePostgresqlDataContainerRequestBody` object."""

    data_dock_id: UUID

    managed_postgresql_user_id: UUID
    """Managed PostgreSQL user whose credentials back the catalog. Must be a
    read-only (`viewer`) user of a DBaaS cluster in the same organization
    — the console derives the connection secret from the user's CRD
    status, so arbitrary secrets can no longer be linked."""

    name: str
    """Trino catalog name."""


class CreatePostgresqlDataContainerRequestBodyParam(t.TypedDict):
    """The JSON of :class:`CreatePostgresqlDataContainerRequestBody` as a dict, keyed by its JSON names: methods take either."""

    data_dock_id: UUID

    managed_postgresql_user_id: UUID
    """Managed PostgreSQL user whose credentials back the catalog. Must be a
    read-only (`viewer`) user of a DBaaS cluster in the same organization
    — the console derives the connection secret from the user's CRD
    status, so arbitrary secrets can no longer be linked."""

    name: str
    """Trino catalog name."""
