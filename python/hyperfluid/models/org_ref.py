# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OrgRef(BaseModel):
    """The `OrgRef` object."""

    organization_id: UUID

    slug: str | None = None
