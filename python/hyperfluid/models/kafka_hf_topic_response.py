# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaHfTopicResponse(BaseModel):
    """The `KafkaHFTopicResponse` object."""

    config: dict[str, str]

    created_at: datetime

    id: UUID

    kafka_service_id: UUID

    name: str

    partitions: int

    status: str

    updated_at: datetime

    message: str | None = None

    observed_partitions: int | None = None

    observed_replicas: int | None = None

    replicas: int | None = None

    topic_id: str | None = None
