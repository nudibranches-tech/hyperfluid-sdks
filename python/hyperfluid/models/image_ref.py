# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ImageRef(BaseModel):
    """One `(digest, image_ref)` pair, the minimal image identity a workload row
    lists."""

    digest: str

    image_ref: str
