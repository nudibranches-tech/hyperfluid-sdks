# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AuditActor(BaseModel):
    """The person behind a decision, when its `oauth_id` resolved to a console user."""

    email: str

    first_name: str

    id: UUID

    last_name: str
