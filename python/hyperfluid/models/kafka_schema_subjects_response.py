# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .kafka_schema_subject_ref import KafkaSchemaSubjectRef


@dataclasses.dataclass(kw_only=True)
class KafkaSchemaSubjectsResponse(BaseModel):
    """The `KafkaSchemaSubjectsResponse` object."""

    subjects: list[KafkaSchemaSubjectRef]

    truncated: bool | None = None
    """The registry holds more subjects than one list answers: these are the first ones in
    name order."""
