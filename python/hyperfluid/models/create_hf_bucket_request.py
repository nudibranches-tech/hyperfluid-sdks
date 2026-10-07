# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateHfBucketRequest(BaseModel):
    """The `CreateHFBucketRequest` object."""

    name: str

    zone_id: str | None | Unset = UNSET
    """Storage zone the bucket lands in; omit for the primary. A non-default
    value must be a zone the org has enabled."""
