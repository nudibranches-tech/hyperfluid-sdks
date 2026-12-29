# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_hf_replication_phase import KafkaHfReplicationPhase
    from .replication_connector_response import ReplicationConnectorResponse


@dataclasses.dataclass(kw_only=True)
class KafkaHfReplicationResponse(BaseModel):
    """The `KafkaHfReplicationResponse` object."""

    connectors: list[ReplicationConnectorResponse]
    """The MirrorMaker 2 connectors and their tasks, as the platform last reported them."""

    created_at: datetime

    harbor_id: UUID
    """The environment of the target cluster, where the replication lives."""

    id: UUID

    name: str

    phase: KafkaHfReplicationPhase

    source_kafka_service_id: UUID

    target_kafka_service_id: UUID

    topics_pattern: str

    updated_at: datetime

    groups_pattern: str | None = None

    message: str | None = None

    replication_factor: int | None = None
    """As set; absent means the target's effective replication factor."""

    sync_group_offsets: bool | None = None
    """As set; absent means the group offsets are synchronized."""

    topics_exclude_pattern: str | None = None
