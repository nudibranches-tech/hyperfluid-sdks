# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SignalBindingsDto(BaseModel):
    """The `SignalBindingsDto` object."""

    channel_ids: list[UUID]

    signal: str
