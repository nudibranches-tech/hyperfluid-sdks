# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EgressOfferAcceptedLog(BaseModel):
    """A reviewer accepted an offer of the platform: the platform rule is enabled
    for the organization by reference."""

    platform_rule: str
