# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateFakerSchemaRequest(BaseModel):
    """The `CreateFakerSchemaRequest` object."""

    description: str

    name: str
