# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SlotUsage(BaseModel):
    """Counted and consumed tokens of one scope target in one 2h slot."""

    consumed_tokens: int

    counted_tokens: int

    scope: str

    scope_key: str
    """`''` for the organization, the environment's id or `unassigned`, the
    model, `<environment id or unassigned>/<model>`, the key's id, or the
    principal's id."""

    slot_start: datetime
