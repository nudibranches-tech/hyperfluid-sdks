# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DownloadServiceAccountResponse(BaseModel):
    """Resolved OAuth credentials for a service account, plus the contextual
    fields (`org`, `org_id`, `api_url`) required by
    `hfctl auth login --service-account`."""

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
