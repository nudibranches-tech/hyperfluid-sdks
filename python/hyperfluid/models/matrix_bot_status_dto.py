# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .matrix_bot_phase import MatrixBotPhase
    from .matrix_bot_room_dto import MatrixBotRoomDto


@dataclasses.dataclass(kw_only=True)
class MatrixBotStatusDto(BaseModel):
    """What the operator reports about the bot's notifier, read live from its custom resource."""

    phase: MatrixBotPhase

    relogin_pending: bool
    """A re-login request is being served."""

    relogin_required: bool
    """The session ended: `POST …/relogin` makes the bot log in again."""

    rooms: list[MatrixBotRoomDto]
    """The rooms the bot's channels name, and where the bot stands in each."""

    device_id: str | None = None
    """The Matrix device the bot lives on, once its first login completed."""

    last_event_at: datetime | None = None

    message: str | None = None
    """What the phase is about; names the action when a re-login is needed."""
