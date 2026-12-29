# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .channel_state import ChannelState


@dataclasses.dataclass(kw_only=True)
class DriveChannelSummary(BaseModel):
    """Shared folder part of the summary."""

    read: ChannelState

    write: ChannelState
