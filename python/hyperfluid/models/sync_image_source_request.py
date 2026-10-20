# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class SyncImageSourceRequest(BaseModel):
    """The `SyncImageSourceRequest` object."""

    allow_downgrade: bool | None | Unset = UNSET
    """Deploy the highest matching tag even when it is lower than the running
    one: the explicit click a downgrade needs."""
