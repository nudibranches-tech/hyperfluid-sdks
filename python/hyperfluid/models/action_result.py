# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ActionResult(BaseModel):
    """Result of executing an [`ActionType`] — the DML ran (and was audited via
    query history); this reports the outcome, not the affected rows."""

    action_type_id: UUID

    executed: bool

    message: str

    operation: str
