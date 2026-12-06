# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SftpConditionView(BaseModel):
    """One of the SFTP conditions the operator sets (`SftpReady`, `SftpExposed`).
    The console turns `reason` into its own words. The operator's message is
    left out: it names the platform's Helm keys, Gateway and port range, which
    are the platform operator's business, not the organization's (ADR-0067 D9)."""

    status: str
    """"True" | "False" | "Unknown"."""

    type: str

    last_transition_time: datetime | None = None

    reason: str | None = None
