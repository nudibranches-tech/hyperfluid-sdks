# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class S3SessionCredentials(BaseModel):
    """The `S3SessionCredentials` object."""

    access_key_id: str

    endpoint: str

    internal_endpoint: str

    region: str
    """Region to sign the requests for: `default`, not `us-east-1`. Wrong value fails every
    signature check."""

    secret_access_key: str

    session_token: str

    tenant: str

    expires_at: datetime | None = None
