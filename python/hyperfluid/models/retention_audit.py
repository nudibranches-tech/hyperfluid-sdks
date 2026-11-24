# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RetentionAudit(BaseModel):
    """A default retention as the audit records it: `GOVERNANCE` or
    `COMPLIANCE`, and its period."""

    mode: str

    days: int | None = None

    years: int | None = None
