# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BackupTargetCrdSpecResponse(BaseModel):
    """The `BackupTargetCrdSpecResponse` object."""

    access_key_secret_name: str

    destination_path: str

    endpoint_url: str

    retention_days: int
    """Effective retention window in days — the spec value, or the platform
    default when the spec leaves it unset."""

    secret_access_key_secret_name: str
