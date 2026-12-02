# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ArgocdRevisionOverride(BaseModel):
    """The `ArgocdRevisionOverride` object."""

    applied: str

    at: datetime

    by_name: str

    original: str
