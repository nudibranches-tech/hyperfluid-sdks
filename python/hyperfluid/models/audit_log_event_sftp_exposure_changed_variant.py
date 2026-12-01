# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_exposure_changed_log import SftpExposureChangedLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventSftpExposureChangedVariant(BaseModel):
    """An organization admin changed where the organization's SFTP front is
    reachable from (ADR-0067 D2): publishing it opens the object storage
    to the internet. Recorded before any zone is written, best-effort like
    S3 session issuance: a platform without the audit pipeline still lets
    the change through."""

    data: SftpExposureChangedLog

    type: t.Literal["sftp_exposure_changed"] = "sftp_exposure_changed"
