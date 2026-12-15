# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ProductDraftSummary(BaseModel):
    """A draft in progress as "My apps" lists it: what it is called and when it was last saved."""

    created_at: datetime

    id: UUID

    name: str

    saved_at: datetime
