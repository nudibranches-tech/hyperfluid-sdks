# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccountPassword(BaseModel):
    """The `AccountPassword` object."""

    updated_at: datetime | None = None
    """When the current password was set."""
