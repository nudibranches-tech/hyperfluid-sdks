# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_schema_subject_ref import KafkaSchemaSubjectRef


@dataclasses.dataclass(kw_only=True)
class KafkaTopicSchemasResponse(BaseModel):
    """The subjects TopicNameStrategy gives a topic: `<topic>-key` and `<topic>-value`, each
    present only when the registry holds it."""

    key_subject: KafkaSchemaSubjectRef | None = None

    value_subject: KafkaSchemaSubjectRef | None = None
