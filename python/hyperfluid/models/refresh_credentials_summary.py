# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RefreshCredentialsSummary(BaseModel):
    """The S3 connections whose credentials were refreshed, with where each new credential came from."""

    pipeline_id: UUID

    refreshed_at: datetime

    sources: list[str]
    """Where the credentials of each refreshed S3 connection came from. Duplicates are kept so
    callers can see one entry per connection."""
