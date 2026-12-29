# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_message import KafkaMessage


@dataclasses.dataclass(kw_only=True)
class KafkaMessagesPage(BaseModel):
    """The `KafkaMessagesPage` object."""

    messages: list[KafkaMessage]

    next_offsets: dict[str, int]
    """Per partition read: where the next read starts."""

    truncated: bool
    """A cap or the 10 s read timeout stopped the read before the partitions were exhausted."""
