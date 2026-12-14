# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EnvironmentHarbor(BaseModel):
    """An organization harbor, as an environment shows it."""

    id: UUID

    name: str

    slug: str
