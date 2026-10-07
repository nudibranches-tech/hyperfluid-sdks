# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AuditLogFreshness(BaseModel):
    """How far the durable audit log has been rolled up. Platform-wide, not per org: the rollup
    advances one watermark for every tenant."""

    complete_as_of: datetime | None = None
    """Every decision ingested up to this instant has been rolled up into the durable log;
    `None` until the first rollup has run (or with no audit warehouse configured)."""
