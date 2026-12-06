# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ChannelTestDto(BaseModel):
    """What the last test sent through a channel came to."""

    at: datetime

    delivered: bool
    """At least one target accepted the message."""
