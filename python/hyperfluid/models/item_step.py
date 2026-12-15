# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_line import ChangeLine
    from .delta_op import DeltaOp


@dataclasses.dataclass(kw_only=True)
class ItemStep(BaseModel):
    """One step of an item's history: the Spec version that added, rewrote or removed it, the Change
    that made that version, who applied it and when (UX revision P1-2)."""

    at: datetime

    op: DeltaOp

    version: int

    by: UUID | None = None

    change: ChangeLine | None = None
