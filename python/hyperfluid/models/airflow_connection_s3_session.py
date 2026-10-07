# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AirflowConnectionS3Session(BaseModel):
    """A short-lived object-store credential for one bucket connection.

    `endpoint` is the IN-CLUSTER gateway address: a session authenticates at the
    gateway that minted it and nowhere else, and the only caller of this route
    runs inside the cluster."""

    access_key_id: str

    endpoint: str

    region: str
    """SigV4 signs over the region: ours is the RGW zonegroup `api_name`
    (`default`), not `us-east-1`."""

    secret_access_key: str

    session_token: str

    expires_at: datetime | None = None
