# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .channel_state import ChannelState


@dataclasses.dataclass(kw_only=True)
class ClipboardChannelSummary(BaseModel):
    """Clipboard part of the summary."""

    from_desktop: ChannelState

    to_desktop: ChannelState

    max_bytes: int | None = None
    """Largest transfer the token allows, bytes (with a clipboard grant)."""
