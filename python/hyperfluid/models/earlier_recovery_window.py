# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EarlierRecoveryWindow(BaseModel):
    """What an archive a database wrote before its current one can restore, kept
    until `expires_at` (ADR-0047 D8)."""

    end: datetime

    expires_at: datetime

    start: datetime
