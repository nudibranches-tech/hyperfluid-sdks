# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .invitation_delivery import InvitationDelivery


@dataclasses.dataclass(kw_only=True)
class IssuedInvitation(BaseModel):
    """A freshly minted invitation. `invite_url` is set only for `link` delivery:
    it carries the raw token and is returned this once, never stored or listed."""

    created_at: datetime

    email: str

    expires_at: datetime

    id: UUID

    organization_id: UUID

    status: str

    delivery: InvitationDelivery | None = None

    invited_by: UUID | None = None
    """`None` for owner-bootstrap invitations sent by the platform cockpit,
    whose admins are not console users."""

    link_generated_at: datetime | None = None
    """When a shareable link was last generated for this invitation."""

    link_generated_by: str | None = None
    """Who last generated a shareable link: the console user's email, or the
    platform label for owner invitations (the admin is logged by the cockpit)."""

    responded_at: datetime | None = None

    role_id: UUID | None = None

    invite_url: str | None = None
