# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .apply_bounce import ApplyBounce
    from .apply_state import ApplyState


@dataclasses.dataclass(kw_only=True)
class ApplyView(BaseModel):
    """An apply as the Change shows it ("Applying", "Sent back")."""

    requested_at: datetime

    requested_by: UUID

    ship: bool
    """Ship (any preset): the apply goes on to Staging, the sign-off and Production."""

    state: ApplyState

    bounce: ApplyBounce | None = None

    finished_at: datetime | None = None
