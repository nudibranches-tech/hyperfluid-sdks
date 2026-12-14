# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .draft_spec import DraftSpec
    from .plan_view import PlanView


@dataclasses.dataclass(kw_only=True)
class DraftEventDoneVariant(BaseModel):
    """The end: the assembled Spec (a draft) or the stored Plan (a Plan), the lines dropped and
    what is still wrong."""

    dropped: int

    issues: list[str]

    type: t.Literal["done"] = "done"

    plan: PlanView | None = None

    spec: DraftSpec | None = None
