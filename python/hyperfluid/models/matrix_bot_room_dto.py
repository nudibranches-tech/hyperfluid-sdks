# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .matrix_bot_room_state import MatrixBotRoomState


@dataclasses.dataclass(kw_only=True)
class MatrixBotRoomDto(BaseModel):
    """The `MatrixBotRoomDto` object."""

    room_id: str

    state: MatrixBotRoomState
