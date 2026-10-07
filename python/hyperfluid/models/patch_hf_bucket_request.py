# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PatchHfBucketRequest(BaseModel):
    """The `PatchHFBucketRequest` object."""

    freeze_writes: bool | None | Unset = UNSET
    """Toggle write freeze. Reads stay unaffected."""

    quota_gb: int | None | Unset = UNSET
    """New per-bucket quota in GB. `Some(0)` clears the quota (admins only)."""
