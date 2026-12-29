# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_payload import KafkaPayload


@dataclasses.dataclass(kw_only=True)
class KafkaHeader(BaseModel):
    """The `KafkaHeader` object."""

    key: str

    value: KafkaPayload
