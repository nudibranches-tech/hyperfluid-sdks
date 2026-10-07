# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaHfServiceResponse(BaseModel):
    """The `KafkaHFServiceResponse` object."""

    broker_replicas: int

    created_at: datetime

    description: str

    harbor_id: UUID

    id: UUID

    min_insync_replicas: int

    name: str

    replication_factor: int

    schema_registry_enabled: bool

    slug: str

    status: str

    storage_size_gb: int

    updated_at: datetime

    bootstrap_servers: str | None = None

    cpu_limit: str | None = None

    cpu_request: str | None = None

    external_bootstrap_servers: str | None = None

    internal_bootstrap_servers: str | None = None

    keycloak_client_id: str | None = None

    memory_limit: str | None = None

    memory_request: str | None = None

    opa_uri: str | None = None

    refreshed_at: datetime | None = None

    schema_registry_url: str | None = None

    token_issuer_endpoint: str | None = None
