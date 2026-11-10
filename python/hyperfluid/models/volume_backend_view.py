# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .volume_access_mode import VolumeAccessMode
    from .volume_mode import VolumeMode


@dataclasses.dataclass(kw_only=True)
class VolumeBackendView(BaseModel):
    """One backend a tenant may pick."""

    access_modes: list[VolumeAccessMode]

    display_name: str

    id: str

    is_default: bool
    """The backend is the `default` below."""

    ready: bool
    """The operator declared the backend `Ready`. A backend that is not is
    listed, but a create naming it is refused."""

    volume_modes: list[VolumeMode]

    description: str | None = None
    """Written by the platform administrator, shown as is."""

    harbors: list[str] | None = None
    """The organization's harbors (slugs) the grant restricts the backend
    to; `null` means every harbor."""
