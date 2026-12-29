# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AirflowConnectionS3Session(BaseModel):
    """A short-lived object-store credential for one bucket connection."""

    access_key_id: str

    endpoint: str

    region: str
    """Region to sign the requests for: `default`, not `us-east-1`. Any other value fails the
    signature check."""

    secret_access_key: str

    session_token: str

    expires_at: datetime | None = None
