# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .app_health_state import AppHealthState


@dataclasses.dataclass(kw_only=True)
class AppHealth(BaseModel):
    """How the version in use runs, and since when it is down when its status says."""

    state: AppHealthState

    since: datetime | None = None
    """On `down`: when the app stopped being ready, as its status records it; absent when it
    records none (an app that is gone)."""
