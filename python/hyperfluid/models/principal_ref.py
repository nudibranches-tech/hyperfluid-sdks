# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PrincipalRef(BaseModel):
    """Who a write is for."""

    display: str

    id: UUID

    principal_type: str
    """`user`: requests are made by, and grant to, people."""
