# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Environment(BaseModel):
    """An environment (harbor) of the organization."""

    id: UUID

    name: str

    slug: str
