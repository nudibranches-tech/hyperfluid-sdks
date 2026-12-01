# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sftp_access import SftpAccess
    from .sftp_key_view import SftpKeyView


@dataclasses.dataclass(kw_only=True)
class SftpAccountView(BaseModel):
    """The `SftpAccountView` object."""

    access: SftpAccess

    authorized_keys: list[SftpKeyView]

    bucket: str
    """The bucket's name in the environment (its `HFBucket` name)."""

    created_at: datetime

    harbor_id: UUID

    id: UUID

    login: str
    """The SSH login name."""

    prefix: str
    """Empty, or `/`-terminated: the directory the login lands in."""

    service_account_id: UUID
    """The console-managed service account that holds the account's grants."""

    source_restriction_unenforceable: bool
    """The account has a source restriction that the SFTP front of its bucket's
    storage zone cannot check (client address `untrusted`, or not published
    yet): every login of the account is refused until the site's datapath
    preserves the client address. The restriction is kept as set, never
    stripped, since dropping it would widen access."""

    updated_at: datetime

    allowed_source_cidrs: list[str] | None = None
    """Absent: no source restriction. An empty list: no source is allowed."""
