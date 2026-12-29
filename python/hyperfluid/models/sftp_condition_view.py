# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SftpConditionView(BaseModel):
    """One of the SFTP conditions the platform sets (`SftpReady`, `SftpExposed`).
    The console turns `reason` into its own words."""

    status: str
    """"True" | "False" | "Unknown"."""

    type: str

    last_transition_time: datetime | None = None

    reason: str | None = None
