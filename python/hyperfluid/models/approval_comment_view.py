# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ApprovalCommentView(BaseModel):
    """The note one approval carries."""

    approval_id: UUID

    text: str
