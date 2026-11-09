# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InvitationLink(BaseModel):
    """A shareable link minted for an existing invitation. Generating it replaces
    the invitation's token, so any link sent or copied earlier stops working."""

    expires_at: datetime

    invite_url: str
