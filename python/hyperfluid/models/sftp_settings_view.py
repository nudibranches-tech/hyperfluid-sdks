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

    public_exposure_available: bool
    """Whether this platform has a public Gateway for SFTP (ADR-0067 D9).
    While false, endpoints are reachable from inside the platform only and
    a move to `tcp_route` is refused; a zone already on `tcp_route` keeps
    it, unpublished. It says the Gateway is configured, not that it works:
    the zone's `SftpExposed` condition says that."""

    zones: list[SftpZoneView]
