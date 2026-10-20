# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RefreshCredentialsSummary(BaseModel):
    """Summary returned by `PipelineCrdPublisher::refresh_pipeline_credentials`.
    Lists which backing source supplied creds for each S3 connection that was
    rewritten: always `s0`, the org's S3 gateway."""

    pipeline_id: UUID

    refreshed_at: datetime

    sources: list[str]
    """Backing source per refreshed S3 connection: `"s0"`. Duplicates are kept
    so callers can see one entry per connection that was patched."""
