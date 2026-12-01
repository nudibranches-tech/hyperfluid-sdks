# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CodeSessionActionLog(BaseModel):
    """Audit payload for a write on a Code session by someone other than its
    owner (ADR-0074)."""

    action: str
    """`delete`, `fork`."""

    harbor_id: UUID

    owner_user_id: str
    """The session owner's identity-provider id."""

    session_id: UUID
