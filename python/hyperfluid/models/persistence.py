# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class Persistence(BaseModel):
    """The `Persistence` object."""

    mount_path: str

    name: str

    size: str
