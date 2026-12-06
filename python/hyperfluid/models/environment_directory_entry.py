# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EnvironmentDirectoryEntry(BaseModel):
    """An environment a member may find by name."""

    name: str

    slug: str
