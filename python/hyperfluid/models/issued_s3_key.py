# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class IssuedS3Key(BaseModel):
    """The `IssuedS3Key` object."""

    access_key_id: str

    endpoint: str
    """The S3 endpoint the key is valid at. No other endpoint accepts it."""

    id: UUID

    key_epoch: int

    region: str

    secret_access_key: str

    tenant: str
