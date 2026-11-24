# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class VolumeFillDto(BaseModel):
    """The `VolumeFillDto` object."""

    name: str
    """The volume's name, as the Volumes list shows it."""

    capacity_bytes: int | None = None
    """The filesystem's capacity in bytes, a little over the volume's size
    (the platform adds the file-system overhead)."""

    used_bytes: int | None = None
    """Bytes used on the volume's filesystem: the guest disk image's blocks,
    so roughly what the guest has written (space it frees inside is only
    returned if it discards)."""
