# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_access_change import SftpAccessChange
    from .sftp_source_cidrs_change import SftpSourceCidrsChange
    from .sftp_text_change import SftpTextChange


@dataclasses.dataclass(kw_only=True)
class SftpAccountUpdatedLog(BaseModel):
    """The access, bucket, prefix or source restriction of an SFTP account
    changed. Only the fields the change touches are present, as
    `{ previous, current }` pairs."""

    account_id: UUID

    actor: UUID

    harbor_id: UUID

    login: str

    organization_id: UUID

    access: SftpAccessChange | None = None

    allowed_source_cidrs: SftpSourceCidrsChange | None = None

    bucket: SftpTextChange | None = None

    prefix: SftpTextChange | None = None
