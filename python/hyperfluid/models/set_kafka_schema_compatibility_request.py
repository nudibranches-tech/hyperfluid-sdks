# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_schema_compatibility_level import (
        KafkaSchemaCompatibilityLevel,
        KafkaSchemaCompatibilityLevelLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class SetKafkaSchemaCompatibilityRequest(BaseModel):
    """The `SetKafkaSchemaCompatibilityRequest` object."""

    level: KafkaSchemaCompatibilityLevel | KafkaSchemaCompatibilityLevelLiteral


class SetKafkaSchemaCompatibilityRequestParam(t.TypedDict):
    """The JSON of :class:`SetKafkaSchemaCompatibilityRequest` as a dict, keyed by its JSON names: methods take either."""

    level: KafkaSchemaCompatibilityLevel | KafkaSchemaCompatibilityLevelLiteral
