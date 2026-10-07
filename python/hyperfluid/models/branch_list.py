# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class BranchList(BaseModel):
    """The `BranchList` object."""

    branches: list[str]
    """All local branches, current included."""

    current: str
    """The currently checked-out branch."""
