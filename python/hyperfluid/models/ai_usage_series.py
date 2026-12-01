# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_usage_point import AiUsagePoint


@dataclasses.dataclass(kw_only=True)
class AiUsageSeries(BaseModel):
    """The `AiUsageSeries` object."""

    key: str
    """Organization id, model name or `{principal_type}:{principal_id}`;
    `__other__` for the folded remainder."""

    label: str

    points: list[AiUsagePoint]
    """One point per step of the window, ascending, zero-filled."""
