# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .kafka_offset_target_kind import (
        KafkaOffsetTargetKind,
        KafkaOffsetTargetKindLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class KafkaOffsetTarget(BaseModel):
    """`timestamp_ms` is required for `timestamp`, `offset` for `offset`; the other kinds take
    neither."""

    kind: KafkaOffsetTargetKind | KafkaOffsetTargetKindLiteral

    offset: int | None | Unset = UNSET

    timestamp_ms: int | None | Unset = UNSET


class _KafkaOffsetTargetParamRequired(t.TypedDict):
    kind: KafkaOffsetTargetKind | KafkaOffsetTargetKindLiteral


class KafkaOffsetTargetParam(_KafkaOffsetTargetParamRequired, total=False):
    """The JSON of :class:`KafkaOffsetTarget` as a dict, keyed by its JSON names: methods take either."""

    offset: int | None

    timestamp_ms: int | None
