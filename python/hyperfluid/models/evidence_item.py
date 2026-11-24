# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EvidenceItem(BaseModel):
    """The `EvidenceItem` object."""

    description: str

    file: str

    line: int
