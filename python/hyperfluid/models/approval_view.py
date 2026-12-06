# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_request_impact import AccessRequestImpact
    from .approval_kind import ApprovalKind
    from .person_view import PersonView


@dataclasses.dataclass(kw_only=True)
class ApprovalView(BaseModel):
    """The `ApprovalView` object."""

    approver: PersonView

    context_recorded: bool
    """A frozen context was recorded with this approval."""

    created_at: datetime

    id: UUID

    kind: ApprovalKind

    comment: str | None = None

    context: AccessRequestImpact | None = None
