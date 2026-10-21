# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Org(BaseModel):
    """An organization is a collection of [Users](super::user::User) and [DataDocks](super::datadock::DataDock)"""

    created_at: datetime

    id: UUID

    name: str

    slug: str

    external_s3_endpoint: str | None = None
    """External HTTPS S3 endpoint for this org's shared object storage — s0's
    own external endpoint (`https://<slug>.s3-gateway.<domain>`), set by
    the operator's OrgStorage reconciler once it is published. `None`
    until provisioned. Never RGW's (ADR-0048 Amendment 1 / decommission
    PR 7, decision 7, 2026-09-30: RGW has no external endpoint at all any
    more)."""

    logs_retention_days: int | None = None
    """Per-organization logs retention, in days (ADR-0020). A query-time
    visibility clamp: the console never surfaces logs older than this to the
    org's members. `None` = no org-specific clamp (the org sees the full
    global window). When set, the valid range is `1..=30` (the global
    vlsingle disk retention, which stays global regardless of this setting)."""
