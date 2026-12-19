# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .invitation_access_summary import InvitationAccessSummary


@dataclasses.dataclass(kw_only=True)
class InvitationPreview(BaseModel):
    """The `InvitationPreview` object."""

    email: str

    expires_at: datetime

    inviter_name: str

    is_accepted: bool

    is_declined: bool

    is_expired: bool

    organization_name: str

    organization_slug: str

    access_summary: InvitationAccessSummary | None = None
