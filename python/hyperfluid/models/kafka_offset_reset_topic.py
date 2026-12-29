# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class KafkaOffsetResetTopic(BaseModel):
    """A topic to reset. Without `partitions`, every partition of the topic."""

    topic: str

    partitions: list[int] | None | Unset = UNSET


class _KafkaOffsetResetTopicParamRequired(t.TypedDict):
    topic: str


class KafkaOffsetResetTopicParam(_KafkaOffsetResetTopicParamRequired, total=False):
    """The JSON of :class:`KafkaOffsetResetTopic` as a dict, keyed by its JSON names: methods take either."""

    partitions: list[int] | None
