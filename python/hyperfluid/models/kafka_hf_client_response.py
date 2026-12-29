# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_client_quotas_dto import KafkaClientQuotasDto
    from .kafka_client_role_dto import KafkaClientRoleDto
    from .kafka_hf_phase import KafkaHfPhase
    from .kafka_registry_access_dto import KafkaRegistryAccessDto


@dataclasses.dataclass(kw_only=True)
class KafkaHfClientResponse(BaseModel):
    """The `KafkaHfClientResponse` object."""

    created_at: datetime

    id: UUID

    kafka_service_id: UUID

    name: str

    phase: KafkaHfPhase

    role: KafkaClientRoleDto

    secret_revealable: bool
    """Whether `reveal` would show a secret now: the client is ready and its current secret
    version was not shown yet."""

    secret_version: int
    """Raised each time the platform creates a new secret for the client."""

    updated_at: datetime

    description: str | None = None

    keycloak_client_id: str | None = None

    message: str | None = None

    principal: str | None = None

    quotas: KafkaClientQuotasDto | None = None

    registry_access: KafkaRegistryAccessDto | None = None
