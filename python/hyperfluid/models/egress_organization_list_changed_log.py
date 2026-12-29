# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class EgressOrganizationListChangedLog(BaseModel):
    """The organization's egress list changed: it follows the platform, or keeps
    its own list of `entries` entries."""

    entries: int

    follows_platform: bool
