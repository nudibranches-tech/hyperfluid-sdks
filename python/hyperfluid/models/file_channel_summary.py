# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .channel_state import ChannelState


@dataclasses.dataclass(kw_only=True)
class FileChannelSummary(BaseModel):
    """File transfer part of the summary."""

    from_desktop: ChannelState

    to_desktop: ChannelState

    extensions: list[str] | None = None
    """Allowed extensions; absent: any."""

    max_bytes: int | None = None
    """Largest file the token allows a file transfer, bytes (with a file
    grant). The shared folder has no size or type limit."""
