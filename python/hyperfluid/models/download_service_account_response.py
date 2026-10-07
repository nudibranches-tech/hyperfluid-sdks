# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DownloadServiceAccountResponse(BaseModel):
    """Resolved OAuth credentials for a service account, plus the contextual
    fields (`org`, `org_id`, `api_url`) required by
    `hfctl auth login --service-account`.

    This is the ONE wire shape for service-account credentials in this crate —
    shared, verbatim, by two handlers:
    - `download_service_account_handler` (user-facing, `GET
      /api/v1/orgs/{organization_id}/service-accounts/{service_account_id}/download`)
    - `dev_workstations::internal_handlers::get_workstation_service_account_credentials`
      (operator-only, `GET
      /internal/orgs/{organization_id}/service-accounts/{service_account_id}/credentials`)

    Both routes appear in different OpenAPI documents (external vs internal)
    but reference this same Rust type, so their schemas can never drift from
    each other. `hf_bin_cli::commands::auth::ServiceAccountFile` is the CLI's
    parse target for the JSON this struct serializes to (either downloaded by
    hand from the console, or materialized into a dev workstation by the
    operator) — see the compile-time shape guard next to that struct."""

    api_url: str
    """Console API base URL the CLI should target (same value used to generate
    the install script)."""

    auth_uri: str

    client_id: str

    client_secret: str

    issuer: str

    org: str
    """Organization slug — lets `hfctl auth login --service-account` configure
    the org automatically, no manual `hfctl config set` needed."""

    org_id: UUID
    """Organization UUID — cached client-side so hfctl skips the slug→id lookup."""

    token_uri: str
