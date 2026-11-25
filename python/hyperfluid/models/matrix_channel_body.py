# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MatrixChannelBody(BaseModel):
    """The bot and room a Matrix channel write names. `room` is a room id (`!…`) or an alias
    (`#…`): an alias is resolved through the bot, and only the id is stored."""

    bot_id: UUID

    room: str


class MatrixChannelBodyParam(t.TypedDict):
    """The JSON of :class:`MatrixChannelBody` as a dict, keyed by its JSON names: methods take either."""

    bot_id: UUID

    room: str
