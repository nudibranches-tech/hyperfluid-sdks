# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeSessionEnvironmentDto(BaseModel):
    """The environment a listed session lives in."""

    id: UUID

    name: str

    slug: str
