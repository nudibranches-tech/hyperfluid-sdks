# this file is @generated
from __future__ import annotations

import dataclasses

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
