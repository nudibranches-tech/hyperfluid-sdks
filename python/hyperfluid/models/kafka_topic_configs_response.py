# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_config_entry import KafkaConfigEntry


@dataclasses.dataclass(kw_only=True)
class KafkaTopicConfigsResponse(BaseModel):
    """The `KafkaTopicConfigsResponse` object."""

    configs: list[KafkaConfigEntry]
