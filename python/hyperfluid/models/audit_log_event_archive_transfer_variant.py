# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .archive_transfer_log import ArchiveTransferLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventArchiveTransferVariant(BaseModel):
    """A principal asked for an archive export or import of a bucket, or
    downloaded an export; or the platform expired a transit export. Carries ids and counts, never object keys."""

    data: ArchiveTransferLog

    type: t.Literal["archive_transfer"] = "archive_transfer"
