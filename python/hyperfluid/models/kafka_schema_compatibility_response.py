# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_schema_compatibility_level import KafkaSchemaCompatibilityLevel


@dataclasses.dataclass(kw_only=True)
class KafkaSchemaCompatibilityResponse(BaseModel):
    """The `KafkaSchemaCompatibilityResponse` object."""

    level: KafkaSchemaCompatibilityLevel

    subject: str
