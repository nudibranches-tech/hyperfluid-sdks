# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_access_setting import SftpAccessSetting


@dataclasses.dataclass(kw_only=True)
class SftpAccountCreatedLog(BaseModel):
    """An SFTP account was created, with its first keys."""

    access: SftpAccessSetting

    account_id: UUID

    actor: UUID
    """The caller's validated Keycloak subject, the same value as the entry's
    `oauth_id`."""

    bucket: str

    harbor_id: UUID

    key_fingerprints: list[str]
    """Fingerprints of the keys the account is created with."""

    login: str

    organization_id: UUID

    prefix: str

    allowed_source_cidrs: list[str] | None = None
    """`null`: no source restriction; `[]`: no source allowed."""
