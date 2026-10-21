# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DowngradeOffer(BaseModel):
    """A lower tag than the running one, deployed only on an explicit request."""

    running: str
    """The tag the app runs, no longer the highest match."""

    tag: str
    """The highest tag that still matches."""
