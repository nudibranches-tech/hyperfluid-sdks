# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DesignRole(BaseModel):
    """A Role as its chip names it."""

    id: str

    name: str
