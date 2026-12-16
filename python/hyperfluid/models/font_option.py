# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FontOption(BaseModel):
    """One entry of the font picker."""

    family: str
