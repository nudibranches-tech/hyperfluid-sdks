# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ScopedBucketRequest(BaseModel):
    """The `ScopedBucketRequest` object."""

    bucket: str

    prefixes: list[str] | None = None
    """Object-key prefixes the key is confined to within `bucket`. Empty means
    the whole bucket. One grant set is written per prefix."""
