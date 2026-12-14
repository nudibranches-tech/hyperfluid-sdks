# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DescribeStarted(BaseModel):
    """The describe Change opened."""

    change_id: UUID

    number: int
