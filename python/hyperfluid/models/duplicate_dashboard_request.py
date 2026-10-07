# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DuplicateDashboardRequest(BaseModel):
    """The `DuplicateDashboardRequest` object."""

    name: str | None | Unset = UNSET
    """Name for the copy; defaults to "Copy of <name>"."""
