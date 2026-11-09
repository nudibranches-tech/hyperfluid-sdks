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
    """Distinguish "field absent" (`None` = keep current value) from "field
    set to JSON `null`" (`Some(None)` = clear the override, reverting to
    inheriting the service's replication factor) — mirrors
    `UpdateKafkaHFServiceRequest`'s `cpu_request`/etc double-Option."""


class UpdateKafkaHfTopicRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateKafkaHfTopicRequest` as a dict, keyed by its JSON names: methods take either."""

    config: dict[str, str] | None
    """Whole-map replace when present (not a deep merge)."""

    partitions: int | None

    replicas: int | None
    """Distinguish "field absent" (`None` = keep current value) from "field
    set to JSON `null`" (`Some(None)` = clear the override, reverting to
    inheriting the service's replication factor) — mirrors
    `UpdateKafkaHFServiceRequest`'s `cpu_request`/etc double-Option."""
