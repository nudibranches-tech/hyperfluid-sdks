# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResourceFamily(BaseModel):
    """One node of the resource hierarchy: a family and the family it nests under."""

    family: str
    """Family key, e.g. `secret`, `data_dock`, `bucket`."""

    parent: str | None = None
    """The family this one nests under (ancestor grants cascade down), or `null`
    for a root / org-scoped family."""
