# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BucketObject(BaseModel):
    """The `BucketObject` object."""

    key: str

    last_modified: str

    size: int

    etag: str | None = None

    storage_class: str | None = None
