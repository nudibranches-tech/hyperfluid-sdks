# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TemplateFakerField(BaseModel):
    """The `TemplateFakerField` object."""

    field_type: str

    name: str

    type_name: str

    generator: str | None = None
