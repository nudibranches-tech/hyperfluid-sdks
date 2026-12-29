# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_grant_dto import KafkaGrantDto
    from .kafka_hf_phase import KafkaHfPhase


@dataclasses.dataclass(kw_only=True)
class KafkaHfAccessResponse(BaseModel):
    """The `KafkaHfAccessResponse` object."""

    created_at: datetime

    full_access: bool

    grants: list[KafkaGrantDto]

    id: UUID

    kafka_service_id: UUID

    name: str

    phase: KafkaHfPhase

    updated_at: datetime

    client_id: UUID | None = None
    """Absent for a system access."""

    managed_by: str | None = None
    """`stream_connector` or `kafka_replication` for an access the platform manages (a user
    can neither edit nor delete it)."""

    message: str | None = None
