# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_exposure_setting import SftpExposureSetting


@dataclasses.dataclass(kw_only=True)
class SftpZoneExposureChange(BaseModel):
    """One storage zone whose exposure the change moves."""

    zone_id: str
    """Catalog id of the storage zone (`default` for the primary)."""

    previous_exposure: SftpExposureSetting | None = None
