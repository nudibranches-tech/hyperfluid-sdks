# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DevWorkstationTranscriptEntry(BaseModel):
    """One entry of a transcript. The event is the typed payload, so the console
    renders an agent request and a terminal command differently without the
    server flattening them into strings first."""

    actor: UUID
    """Keycloak subject of the person who did this."""

    event: dict[str, t.Any]

    id: UUID

    recorded_at: datetime
