# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CheckoutRequest(BaseModel):
    """The `CheckoutRequest` object."""

    branch: str
    """Branch to switch to (or create when `create` is true)."""

    create: bool | None = None
    """Create the branch from the current HEAD instead of switching to an
    existing one (`git checkout -b`)."""
