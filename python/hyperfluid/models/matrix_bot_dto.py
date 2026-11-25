# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .matrix_bot_preset import MatrixBotPreset
    from .matrix_bot_status_dto import MatrixBotStatusDto


@dataclasses.dataclass(kw_only=True)
class MatrixBotDto(BaseModel):
    """The `MatrixBotDto` object."""

    allow_unencrypted_rooms: bool

    created_at: datetime

    id: UUID

    name: str

    password_secret_id: UUID

    preset: MatrixBotPreset

    recovery_key_secret_id: UUID

    status: MatrixBotStatusDto

    updated_at: datetime

    user_id: str
    """The bot's MXID."""

    homeserver_url: str | None = None
    """Generic preset only."""
