# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_zone_view import SftpZoneView


@dataclasses.dataclass(kw_only=True)
class SftpSettingsView(BaseModel):
    """The organization's SFTP settings, one entry per storage zone."""

    zones: list[SftpZoneView]
