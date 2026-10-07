# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OpenDataColumnResponse(BaseModel):
    """The `OpenDataColumnResponse` object."""

    description: str

    name: str

    trino_type: str
