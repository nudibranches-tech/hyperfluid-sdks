# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KafkaSchemaVersionsResponse(BaseModel):
    """The `KafkaSchemaVersionsResponse` object."""

    versions: list[int]
