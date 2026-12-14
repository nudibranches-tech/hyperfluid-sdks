# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .blocker import Blocker
    from .change_view import ChangeView
    from .next_step import NextStep


@dataclasses.dataclass(kw_only=True)
class ShipResult(BaseModel):
    """`POST changes/{change_id}/ship`: how far Ship took the Change, and what stopped it."""

    change: ChangeView

    reached: NextStep

    stopped_by: Blocker | None = None
