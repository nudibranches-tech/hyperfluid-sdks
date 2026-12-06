# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OwnUsageCell(BaseModel):
    """The organization's own typical use of a model for one hour of the week."""

    average_tokens: float
    """Average tokens per week-hour over the window."""

    hour: int

    weekday: int
