# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AuditLogFreshness(BaseModel):
    """How far the durable audit log has been rolled up. Platform-wide, not per org: the rollup
    advances one watermark for every tenant."""

    collection_enabled: bool
    """`false` when this platform has no audit warehouse: every audit read is then empty because
    nothing is recorded, not because nothing happened."""

    complete_as_of: datetime | None = None
    """Every decision ingested up to this instant has been rolled up into the durable log;
    absent until the first rollup has run (or with no audit warehouse configured)."""
