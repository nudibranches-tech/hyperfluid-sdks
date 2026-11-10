# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .rabbit_mq_plugin import RabbitMqPlugin


@dataclasses.dataclass(kw_only=True)
class HfRabbitMqResponse(BaseModel):
    """The `HfRabbitMqResponse` object."""

    created_at: datetime

    harbor_id: UUID

    id: UUID

    name: str

    organization_id: UUID

    plugins: list[RabbitMqPlugin]

    slug: str

    tags: list[str]

    updated_at: datetime

    amqp_port: int | None = None

    description: str | None = None

    host: str | None = None

    image: str | None = None
    """Pinned image; absent when the broker tracks the platform default."""

    management_port: int | None = None

    message: str | None = None

    phase: str | None = None

    ready_replicas: int | None = None

    replicas: int | None = None
    """Pinned node count; absent when the user did not set it."""

    storage: str | None = None
    """Pinned volume size; absent when the user did not set it."""
