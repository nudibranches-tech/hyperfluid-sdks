# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ConditionView(BaseModel):
    """Generic Kubernetes-style condition surfaced to the console UI."""

    status: str
    """"True" | "False" | "Unknown"."""

    type: str

    last_transition_time: datetime | None = None

    message: str | None = None

    reason: str | None = None
