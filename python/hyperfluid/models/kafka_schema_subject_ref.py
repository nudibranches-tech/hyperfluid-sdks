# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_schema_compatibility_level import KafkaSchemaCompatibilityLevel
    from .kafka_schema_type import KafkaSchemaType


@dataclasses.dataclass(kw_only=True)
class KafkaSchemaSubjectRef(BaseModel):
    """A subject with the facts the list shows: its latest version, language and compatibility."""

    compatibility: KafkaSchemaCompatibilityLevel

    latest_version: int

    schema_type: KafkaSchemaType

    subject: str
