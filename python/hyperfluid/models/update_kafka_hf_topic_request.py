# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateKafkaHfTopicRequest(BaseModel):
    """The `UpdateKafkaHFTopicRequest` object."""

    config: dict[str, str] | None | Unset = UNSET
    """Whole-map replace when present (not a deep merge)."""

    partitions: int | None | Unset = UNSET

    replicas: int | None | Unset = UNSET
    """Replication factor of the topic. Omit it to keep the current value; `null` clears it,
    and the topic follows the cluster's replication factor."""


class UpdateKafkaHfTopicRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateKafkaHfTopicRequest` as a dict, keyed by its JSON names: methods take either."""

    config: dict[str, str] | None
    """Whole-map replace when present (not a deep merge)."""

    partitions: int | None

    replicas: int | None
    """Replication factor of the topic. Omit it to keep the current value; `null` clears it,
    and the topic follows the cluster's replication factor."""
