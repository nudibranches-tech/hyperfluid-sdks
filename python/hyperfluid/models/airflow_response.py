# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AirflowResponse(BaseModel):
    """The `AirflowResponse` object."""

    created_at: datetime

    description: str

    harbor_id: UUID

    id: UUID

    name: str

    organization_id: UUID

    slug: str

    status: str

    tags: list[str]

    triggerer_enabled: bool

    updated_at: datetime

    cpu_limit: str | None = None

    cpu_request: str | None = None

    dag_bucket: str | None = None

    managed_postgresql_name: str | None = None

    memory_limit: str | None = None

    memory_request: str | None = None

    runtime_image: str | None = None

    service_account: str | None = None

    web_url: str | None = None
