# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .stream_connector_state_dto import StreamConnectorStateDto
    from .stream_connector_task_response import StreamConnectorTaskResponse


@dataclasses.dataclass(kw_only=True)
class StreamConnectorResponse(BaseModel):
    """The `StreamConnectorResponse` object."""

    config: dict[str, t.Any]

    created_at: datetime

    harbor_id: UUID

    has_credentials: bool
    """Whether the connector holds credentials. Their values are never returned."""

    id: UUID

    kafka_service_id: UUID

    kind: str

    name: str

    organization_id: UUID

    phase: str
    """`Pending`, `Running`, `Paused`, `Stopped`, `Failed` or `Deleting`."""

    tasks: list[StreamConnectorTaskResponse]

    updated_at: datetime

    connector_state: str | None = None
    """The Kafka Connect state of the connector (`RUNNING`, `FAILED`...)."""

    message: str | None = None

    state: StreamConnectorStateDto | None = None

    tasks_max: int | None = None
