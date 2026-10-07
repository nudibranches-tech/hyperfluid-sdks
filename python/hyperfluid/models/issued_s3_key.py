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
    """A long-lived key is only valid at the gateway; presenting it to RGW
    answers `InvalidAccessKeyId`."""

    id: UUID

    key_epoch: int

    region: str

    secret_access_key: str

    tenant: str
