# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_usage_totals import AiUsageTotals
    from .usage_source import UsageSource


@dataclasses.dataclass(kw_only=True)
class AiUsageSummaryResponse(BaseModel):
    """The `AiUsageSummaryResponse` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "from_": "from",
    }

    current: AiUsageTotals

    from_: datetime

    source: UsageSource

    to: datetime

    previous: AiUsageTotals | None = None
