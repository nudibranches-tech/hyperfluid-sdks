# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SftpConditionView(BaseModel):
    """One of the SFTP conditions the operator sets (`SftpReady`, `SftpExposed`)."""

    status: str
    """"True" | "False" | "Unknown"."""

    type: str

    last_transition_time: datetime | None = None

    message: str | None = None

    reason: str | None = None
