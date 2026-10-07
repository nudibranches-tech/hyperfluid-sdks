# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class SetOrgSettingsBody(BaseModel):
    """The `SetOrgSettingsBody` object."""

    scan_interval_hours: int | None | Unset = UNSET
