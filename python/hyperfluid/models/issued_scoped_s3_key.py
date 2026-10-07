# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class IssuedScopedS3Key(BaseModel):
    """The `IssuedScopedS3Key` object."""

    access_key_id: str

    endpoint: str
    """A long-lived key is only valid at the gateway; RGW answers `InvalidAccessKeyId`."""

    id: UUID

    key_epoch: int

    permissions: list[str]

    region: str

    scopes: list[str]

    secret_access_key: str

    service_account_client_id: str

    service_account_id: UUID
    """The dedicated, customer-owned service account created to carry this key's
    grants. Revoke the key, or delete this account, to end the credential."""

    tenant: str
