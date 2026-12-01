# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_exposure_setting import SftpExposureSetting
    from .sftp_zone_exposure_change import SftpZoneExposureChange


@dataclasses.dataclass(kw_only=True)
class SftpExposureChangedLog(BaseModel):
    """Audit payload for an organization admin's SFTP exposure change. Recorded
    once per request that moves at least one zone, before any zone is written;
    a request that moves none records nothing.

    Zones can disagree before the change (one written by an earlier request,
    another not reached by the feature sync yet), so the previous exposure is
    recorded per zone rather than as one value. Zones already at the requested
    exposure are left out: they did not change."""

    actor: UUID
    """The caller's validated Keycloak subject, the same value as the
    entry's `oauth_id`."""

    exposure: SftpExposureSetting

    organization_id: UUID

    zones: list[SftpZoneExposureChange]
    """The zones the change moves, primary zone first."""
