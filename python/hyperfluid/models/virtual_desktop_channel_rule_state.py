# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VirtualDesktopChannelRuleState(BaseModel):
    """One side of a change of an organization's channel rule: the rights (grant names) and the limits it allows."""

    rights: list[str]
    """Grant names the organization allows (`clipboard_to_host`,
    `file_from_host`, `audio_out`, `drive_to_host`…)."""

    clipboard_max_bytes: int | None = None
    """Largest clipboard transfer, bytes; absent = Bluewarp's default (1 MiB)."""

    file_extensions: list[str] | None = None
    """Allowed file extensions; absent = any."""

    file_max_bytes: int | None = None
    """Largest file, bytes; absent = Bluewarp's default (100 MiB)."""
