# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .settings_change import SettingsChange


@dataclasses.dataclass(kw_only=True)
class SettingsHistoryEntry(BaseModel):
    """A line of the settings history: who, when, from → to."""

    at: datetime

    changes: list[SettingsChange]

    id: UUID

    recovered: bool

    by: UUID | None = None
    """Absent on a recovered line that did not name the person."""
