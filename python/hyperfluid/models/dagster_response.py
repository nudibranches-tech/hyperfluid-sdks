# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DagsterResponse(BaseModel):
    """The `DagsterResponse` object."""

    created_at: datetime

    description: str

    harbor_id: UUID

    id: UUID

    name: str

    organization_id: UUID

    slug: str

    status: str

    tags: list[str]

    updated_at: datetime

    webserver_replicas: int

    code_location_image: str | None = None

    compute_log_bucket: str | None = None

    cpu_limit: str | None = None

    cpu_request: str | None = None

    managed_postgresql_name: str | None = None

    memory_limit: str | None = None

    memory_request: str | None = None

    webserver_url: str | None = None
