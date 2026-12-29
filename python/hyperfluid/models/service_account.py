# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ServiceAccount(BaseModel):
    """The `ServiceAccount` object."""

    created_at: datetime

    enabled: bool
    """`false` means the account cannot obtain new tokens."""

    iam_sa_client_id: str
    """The client id the service account signs in with."""

    iam_sa_credentials_path: str
    """The secret path in the secret store for the service account credentials."""

    iam_sa_id: UUID
    """Internal id of the service account's client. It is NOT the client id."""

    id: UUID

    name: str

    organization_id: UUID

    public_client: bool
    """Whether the service account's client is public (it has no secret)."""

    updated_at: datetime

    description: str | None = None

    iam_sa_subject: UUID | None = None
    """Identity subject of the service account: the `sub` claim of its tokens. Absent for a public
    client, and until the platform has recorded it."""

    managed_by_resource_id: UUID | None = None

    managed_by_resource_type: str | None = None
    """`ResourceType` key of the owning resource
    (`backup_target` | `registry` | `airflow` | `data_dock`), `null` when
    customer-owned."""
