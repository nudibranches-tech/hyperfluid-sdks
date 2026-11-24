# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class S3VersionedKey(BaseModel):
    """An object version a versioned delete named, as the gateway records it."""

    key: str

    version_id: str
