# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .channel_right import ChannelRight


@dataclasses.dataclass(kw_only=True)
class EffectiveChannelsView(BaseModel):
    """What a session of the organization can get from layers 1 to 3 (each
    desktop and its host may narrow it further)."""

    clipboard_max_bytes: int
    """Largest clipboard transfer, bytes."""

    file_max_bytes: int
    """Largest file of a file transfer, bytes. The shared folder has no size
    limit."""

    rights: list[ChannelRight]

    file_extensions: list[str] | None = None
    """The extensions a file transfer accepts; absent: any. The shared folder
    has no type limit."""
