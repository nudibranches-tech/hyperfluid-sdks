# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .slot_usage import SlotUsage


@dataclasses.dataclass(kw_only=True)
class SlotHistory(BaseModel):
    """`GET .../sapience/budgets/slots` answer."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    from_: datetime

    slots: list[SlotUsage]
    """Oldest first. Cut at 20 000 rows: `truncated` says so."""

    to: datetime

    truncated: bool
