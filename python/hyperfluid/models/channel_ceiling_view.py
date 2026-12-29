# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .channel_family_ceiling import ChannelFamilyCeiling


@dataclasses.dataclass(kw_only=True)
class ChannelCeilingView(BaseModel):
    """What the organization may allow at most (layers 1 and 2)."""

    clipboard_max_bytes: int
    """Largest clipboard limit the organization may set, bytes."""

    families: list[ChannelFamilyCeiling]

    file_max_bytes: int
    """Largest file limit the organization may set, bytes. File transfer only:
    the shared folder has no size limit."""
