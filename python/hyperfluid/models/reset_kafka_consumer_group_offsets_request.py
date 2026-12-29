# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_offset_reset_topic import (
        KafkaOffsetResetTopic,
        KafkaOffsetResetTopicParam,
    )
    from .kafka_offset_target import KafkaOffsetTarget, KafkaOffsetTargetParam


@dataclasses.dataclass(kw_only=True)
class ResetKafkaConsumerGroupOffsetsRequest(BaseModel):
    """The `ResetKafkaConsumerGroupOffsetsRequest` object."""

    dry_run: bool
    """Required: a reset the caller forgot to flag is never run by default."""

    target: KafkaOffsetTarget | KafkaOffsetTargetParam

    topics: t.Sequence[KafkaOffsetResetTopic | KafkaOffsetResetTopicParam]


class ResetKafkaConsumerGroupOffsetsRequestParam(t.TypedDict):
    """The JSON of :class:`ResetKafkaConsumerGroupOffsetsRequest` as a dict, keyed by its JSON names: methods take either."""

    dry_run: bool
    """Required: a reset the caller forgot to flag is never run by default."""

    target: KafkaOffsetTarget | KafkaOffsetTargetParam

    topics: t.Sequence[KafkaOffsetResetTopic | KafkaOffsetResetTopicParam]
