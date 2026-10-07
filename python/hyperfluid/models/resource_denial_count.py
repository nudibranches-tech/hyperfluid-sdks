# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResourceDenialCount(BaseModel):
    """Count of denials for a resource."""

    count: int

    resource_path: str
