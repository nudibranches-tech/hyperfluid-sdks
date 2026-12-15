# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DesignCheck(BaseModel):
    """One check over the renders: "Contrast · 1 finding", or not run."""

    check: str
    """`contrast`, `keyboard`, `tokens`, `translations`, `vocabulary`."""

    findings: int

    ran: bool
    """The capture ran it: false while nothing was captured (shown "—")."""
