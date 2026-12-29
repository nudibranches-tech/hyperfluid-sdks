# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateKafkaHfReplicationRequest(BaseModel):
    """The `CreateKafkaHfReplicationRequest` object."""

    name: str
    """A DNS label of at most 63 characters, unique in the environment."""

    source_kafka_service_id: UUID
    """The cluster to replicate from: of the same organization, in this environment or
    another (then the caller needs `kafka_hf_topic:read_messages` and
    `kafka_hf_access:create` on it). In `grants` authorization mode."""

    target_kafka_service_id: UUID
    """The cluster to replicate into: in this environment, in `grants` authorization mode."""

    topics_pattern: str
    """`|`-separated terms, each a name of letters, digits, `.`, `_` and `-`, optionally
    followed by `.*` (a prefix). Anything else is a 422 `KAFKA_REPLICATION_PATTERN_UNSUPPORTED`."""

    groups_pattern: str | None | Unset = UNSET
    """The consumer groups to replicate, in the grammar of `topics_pattern`. Absent: none."""

    replication_factor: int | None | Unset = UNSET
    """1 to 10. Absent: the target's effective replication factor."""

    sync_group_offsets: bool | None | Unset = UNSET
    """Absent: true."""

    topics_exclude_pattern: str | None | Unset = UNSET
    """A regular expression of topics to leave out; the platform's internal topics are always
    left out."""


class _CreateKafkaHfReplicationRequestParamRequired(t.TypedDict):
    name: str
    """A DNS label of at most 63 characters, unique in the environment."""

    source_kafka_service_id: UUID
    """The cluster to replicate from: of the same organization, in this environment or
    another (then the caller needs `kafka_hf_topic:read_messages` and
    `kafka_hf_access:create` on it). In `grants` authorization mode."""

    target_kafka_service_id: UUID
    """The cluster to replicate into: in this environment, in `grants` authorization mode."""

    topics_pattern: str
    """`|`-separated terms, each a name of letters, digits, `.`, `_` and `-`, optionally
    followed by `.*` (a prefix). Anything else is a 422 `KAFKA_REPLICATION_PATTERN_UNSUPPORTED`."""


class CreateKafkaHfReplicationRequestParam(
    _CreateKafkaHfReplicationRequestParamRequired, total=False
):
    """The JSON of :class:`CreateKafkaHfReplicationRequest` as a dict, keyed by its JSON names: methods take either."""

    groups_pattern: str | None
    """The consumer groups to replicate, in the grammar of `topics_pattern`. Absent: none."""

    replication_factor: int | None
    """1 to 10. Absent: the target's effective replication factor."""

    sync_group_offsets: bool | None
    """Absent: true."""

    topics_exclude_pattern: str | None
    """A regular expression of topics to leave out; the platform's internal topics are always
    left out."""
