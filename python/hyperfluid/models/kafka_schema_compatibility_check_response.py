# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaSchemaCompatibilityCheckResponse(BaseModel):
    """The `KafkaSchemaCompatibilityCheckResponse` object."""

    is_compatible: bool

    messages: list[str]
