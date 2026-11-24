# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BucketObjectVersion(BaseModel):
    """One version of an object, or the delete marker a delete left in its place."""

    is_delete_marker: bool

    is_latest: bool
    """Whether this is what a plain read of the key answers. A latest delete
    marker means the key reads as deleted."""

    key: str

    last_modified: str

    version_id: str
    """`null` names the version written before versioning was enabled."""

    etag: str | None = None

    size: int | None = None
    """Absent on a delete marker."""
