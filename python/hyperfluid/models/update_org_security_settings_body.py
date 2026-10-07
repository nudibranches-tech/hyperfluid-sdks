# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateOrgSecuritySettingsBody(BaseModel):
    """Request to update organization security settings."""

    office_hours_enabled: bool | None | Unset = UNSET

    office_hours_end_utc: str | None | Unset = UNSET

    office_hours_start_utc: str | None | Unset = UNSET

    zero_trust_mode: bool | None | Unset = UNSET
