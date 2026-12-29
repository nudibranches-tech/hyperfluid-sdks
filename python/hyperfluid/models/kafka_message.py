# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_header import KafkaHeader
    from .kafka_payload import KafkaPayload
    from .kafka_timestamp_type import KafkaTimestampType


@dataclasses.dataclass(kw_only=True)
class KafkaMessage(BaseModel):
    """The `KafkaMessage` object."""

    headers: list[KafkaHeader]

    key: KafkaPayload

    offset: int

    partition: int

    timestamp_type: KafkaTimestampType

    value: KafkaPayload

    timestamp_ms: int | None = None
    """Milliseconds since the Unix epoch; `null` when the broker holds none."""
