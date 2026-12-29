# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RegisterKafkaSchemaResponse(BaseModel):
    """The global id the registry gave the schema (an existing id when the text was registered
    before)."""

    id: int
