# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AuthzBreakGlassUsedLog(BaseModel):
    """Audit payload for a break-glass bypass. One entry per authorized request that
    resolved via the platform recovery subject."""

    action: str
    """The action that was allowed (`<resource_type>:<action>`)."""

    resource_hrn: str
    """Canonical HRN of the targeted resource."""

    subject: str
    """The break-glass subject that was used."""
