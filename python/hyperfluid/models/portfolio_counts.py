# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PortfolioCounts(BaseModel):
    """The chips above the table."""

    changing: int
    """Apps with work in progress."""

    in_use: int
    """Apps with a version in use."""

    waiting_approval: int
    """Apps with a version waiting for the approvals the rules ask."""
