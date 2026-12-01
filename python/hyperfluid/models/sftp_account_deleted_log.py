# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SftpAccountDeletedLog(BaseModel):
    """An SFTP account, its identity and its grants were deleted."""

    account_id: UUID

    actor: UUID

    harbor_id: UUID

    login: str

    organization_id: UUID
