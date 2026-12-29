# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateKafkaHfReplicationRequest(BaseModel):
    """A field absent keeps its value; `null` clears an optional one. The source, the target and
    the name cannot change."""

    groups_pattern: str | None | Unset = UNSET

    replication_factor: int | None | Unset = UNSET

    sync_group_offsets: bool | None | Unset = UNSET

    topics_exclude_pattern: str | None | Unset = UNSET

    topics_pattern: str | None | Unset = UNSET


class UpdateKafkaHfReplicationRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateKafkaHfReplicationRequest` as a dict, keyed by its JSON names: methods take either."""

    groups_pattern: str | None

    replication_factor: int | None

    sync_group_offsets: bool | None

    topics_exclude_pattern: str | None

    topics_pattern: str | None
