# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class TargetLine(BaseModel):
    """The `TargetLine` object."""

    label: str
    """A role name, or a permission key for a single-permission grant."""

    ends_at: datetime | None = None

    scope_path: str | None = None
