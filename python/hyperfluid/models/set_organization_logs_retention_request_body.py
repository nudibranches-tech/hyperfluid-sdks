# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class SetOrganizationLogsRetentionRequestBody(BaseModel):
    """Body to set an org's per-org logs retention (ADR-0020 query-time visibility
    clamp). `null` clears the clamp (the org sees the full global window); a
    value must be within `1..=30` days."""

    logs_retention_days: int | None | Unset = UNSET
