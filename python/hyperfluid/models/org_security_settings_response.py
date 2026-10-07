# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OrgSecuritySettingsResponse(BaseModel):
    """Response for organization security settings."""

    created_at: datetime

    office_hours_enabled: bool

    organization_id: UUID

    updated_at: datetime

    zero_trust_mode: bool

    office_hours_end_utc: str | None = None

    office_hours_start_utc: str | None = None
