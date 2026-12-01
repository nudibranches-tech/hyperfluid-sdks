# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .approval_kind import ApprovalKind
    from .person_view import PersonView


@dataclasses.dataclass(kw_only=True)
class ApprovalView(BaseModel):
    """The `ApprovalView` object."""

    approver: PersonView

    created_at: datetime

    kind: ApprovalKind

    comment: str | None = None
