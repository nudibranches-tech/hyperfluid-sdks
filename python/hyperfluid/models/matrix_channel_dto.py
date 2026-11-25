# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MatrixChannelDto(BaseModel):
    """The bot and room of a Matrix channel."""

    bot_id: UUID

    room_id: str
    """The room id the alerts are posted to."""

    bot_name: str | None = None
    """The bot's display name, `None` for a bot that no longer exists."""

    room_label: str | None = None
    """The alias the room was named by, when it was, for display."""
