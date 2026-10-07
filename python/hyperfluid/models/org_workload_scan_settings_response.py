# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OrgWorkloadScanSettingsResponse(BaseModel):
    """The `OrgWorkloadScanSettingsResponse` object."""

    effective_hours: int

    platform_effective_hours: int

    org_override_hours: int | None = None
