# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edit_op import EditOp
    from .journey import Journey


@dataclasses.dataclass(kw_only=True)
class DraftEventJourneyVariant(BaseModel):
    """The ordered steps a Role takes. `journey` is absent for a remove."""

    id: str

    op: EditOp

    type: t.Literal["journey"] = "journey"

    journey: Journey | None = None
