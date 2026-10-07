# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FakerFieldType(BaseModel):
    """The `FakerFieldType` object."""

    category: str

    description: str

    field_type: str

    name: str

    generator: str | None = None
