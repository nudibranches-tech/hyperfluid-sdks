# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkKafkaClientDto(BaseModel):
    """An `application` Kafka client of a `grants`-mode cluster of the same harbor."""

    client_id: UUID


class FlinkKafkaClientDtoParam(t.TypedDict):
    """The JSON of :class:`FlinkKafkaClientDto` as a dict, keyed by its JSON names: methods take either."""

    client_id: UUID
