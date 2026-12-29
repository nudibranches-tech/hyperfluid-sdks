# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VirtualDesktopChannelLimits(BaseModel):
    """The channel limits of a virtual desktop session, as its
    token carries them. The host may enforce lower ones (its own ceiling)."""

    clipboard_max_bytes: int | None = None
    """Largest clipboard transfer, bytes. Present with a clipboard grant."""

    file_extensions: list[str] | None = None
    """Allowed file extensions (lowercase, without the dot). Absent: any."""

    file_max_bytes: int | None = None
    """Largest file of a file transfer, bytes. Present with a file grant. The
    shared folder has no size or type limit."""
