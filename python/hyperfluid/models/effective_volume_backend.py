# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .resolution_source import ResolutionSource


@dataclasses.dataclass(kw_only=True)
class EffectiveVolumeBackend(BaseModel):
    """The backend a volume sits on, as a read DTO shows it."""

    display_name: str
    """The backend's display name; its id when the backend no longer exists."""

    id: str
    """The backend id (`VolumeBackend` name)."""

    revoked: bool
    """Under `Enforced`, the backend is no longer granted to this harbor (or
    no longer exists): the volume keeps working, but no new volume may be
    placed there."""

    source: ResolutionSource
