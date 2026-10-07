# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RefreshCredentialsSummary(BaseModel):
    """Summary returned by `PipelineCrdPublisher::refresh_pipeline_credentials`.
    Lists which backing source (`legacy` per-DataDock Vault, `shared_rgw` per-Org
    RGW) supplied creds for each S3 connection that was rewritten."""

    pipeline_id: UUID

    refreshed_at: datetime

    sources: list[str]
    """Backing source per refreshed S3 connection. Values are `"legacy"` or
    `"shared_rgw"`. Duplicates are kept so callers can see one entry per
    connection that was patched."""
