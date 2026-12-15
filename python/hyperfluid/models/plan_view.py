# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .invariant_result import InvariantResult
    from .plan_doc import PlanDoc
    from .plan_scope import PlanScope
    from .plan_source import PlanSource
    from .plan_task import PlanTask
    from .review_note import ReviewNote


@dataclasses.dataclass(kw_only=True)
class PlanView(BaseModel):
    """The current Plan of a Change, with what the machine says about it now."""

    created_at: datetime

    doc: PlanDoc

    hash: str

    invariants: list[InvariantResult]
    """I1 to I9 as they stand now: approvals, the Spec and the Tree move after a Plan is made."""

    notes: list[ReviewNote]

    plan_id: UUID

    revision: int

    scope: PlanScope

    source: PlanSource

    stale: bool
    """What the Change and the Tree say no longer equals the Plan's derived parts: edit or
    generate it again before it is approved."""

    tasks: list[PlanTask]

    created_by: UUID | None = None
