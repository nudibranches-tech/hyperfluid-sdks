# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateKafkaHfTopicRequest(BaseModel):
    """The `CreateKafkaHFTopicRequest` object."""

    name: str

    config: dict[str, str] | None = None

    partitions: int | None = None

    replicas: int | None | Unset = UNSET
    """`None` = inherit the owning KafkaHFService's `replication_factor`."""


class _CreateKafkaHfTopicRequestParamRequired(t.TypedDict):
    name: str


class CreateKafkaHfTopicRequestParam(
    _CreateKafkaHfTopicRequestParamRequired, total=False
):
    """The JSON of :class:`CreateKafkaHfTopicRequest` as a dict, keyed by its JSON names: methods take either."""

    config: dict[str, str]

    partitions: int

    replicas: int | None
    """`None` = inherit the owning KafkaHFService's `replication_factor`."""
