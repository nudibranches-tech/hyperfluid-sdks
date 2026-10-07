# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AutoSuspendInput(BaseModel):
    """Idle auto-suspend policy."""

    enabled: bool | None = None

    idle_minutes: int | None = None
