# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SetBindingsBody(BaseModel):
    """The `SetBindingsBody` object."""

    channel_ids: list[UUID]
    """Channels that receive this signal. Empty = every enabled channel."""
