# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class MultipartPartUrl(BaseModel):
    """The `MultipartPartUrl` object."""

    part_number: int

    upload_url: str
