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
    """Mirrored from the CRD. `false` means the account cannot obtain new tokens."""

    iam_sa_client_id: str
    """The client_id of the Keycloak client."""

    iam_sa_credentials_path: str
    """The secret path in the secret store for the service account credentials."""

    iam_sa_id: UUID
    """This is the storage ID of the Keycloak client NOT the client_id."""

    id: UUID

    name: str

    organization_id: UUID

    public_client: bool
    """Mirrored from the `ServiceAccount` CRD by the operator. Kept on the row
    so the list screen can show and filter the client type without reading
    custom resources."""

    updated_at: datetime

    description: str | None = None

    iam_sa_subject: UUID | None = None
    """Keycloak's id for the client's service-account user — equal to the
    `sub` claim on tokens the client mints via `client_credentials`.
    `None` for a public client (which has no service-account user) or a
    row not yet reconciled by the operator or authenticated since this
    column was added. Read-time actor enrichment resolves an audited
    `oauth_id` against this column so a service account's name shows up
    in the audit trail without querying Keycloak."""

    managed_by_resource_id: UUID | None = None

    managed_by_resource_type: str | None = None
    """[`ResourceType`] key of the owning resource
    (`backup_target` | `registry` | `airflow` | `data_dock`), `null` when
    customer-owned."""
