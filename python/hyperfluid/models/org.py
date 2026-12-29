# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Org(BaseModel):
    """An organization: a collection of users and data docks."""

    created_at: datetime

    id: UUID

    name: str

    slug: str

    external_s3_endpoint: str | None = None
    """External HTTPS S3 endpoint of the organization's object storage. Absent until provisioned."""

    logs_retention_days: int | None = None
    """Per-organization logs retention, in days. A query-time
    visibility clamp: the console never surfaces logs older than this to the
    org's members. Absent = no org-specific clamp (the org sees the full
    global window). When set, the valid range is `1..=30` (the global
    vlsingle disk retention, which stays global regardless of this setting)."""
