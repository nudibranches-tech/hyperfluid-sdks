# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .preview_power import PreviewPower
    from .stop_cause import StopCause


@dataclasses.dataclass(kw_only=True)
class PreviewPowerView(BaseModel):
    """The state of a Preview, with its origin: since when, and who stopped it."""

    power: PreviewPower

    since: datetime | None = None
    """When the Preview entered this state; absent when it was not recorded."""

    stop_cause: StopCause | None = None

    stopped_by: UUID | None = None
    """The person who stopped it (`stop_cause: person`)."""
