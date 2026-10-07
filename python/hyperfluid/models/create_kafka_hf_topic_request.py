# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateKafkaHfTopicRequest(BaseModel):
    """The `CreateKafkaHFTopicRequest` object."""

    name: str

    config: dict[str, str] | None = None

    partitions: int | None = None

    replicas: int | None | Unset = UNSET
    """`None` = inherit the owning KafkaHFService's `replication_factor`."""
