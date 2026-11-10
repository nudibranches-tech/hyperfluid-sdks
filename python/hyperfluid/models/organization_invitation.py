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
class OrganizationInvitation(BaseModel):
    """An invitation row as returned to API callers.

    The token itself is deliberately absent: only its SHA-256 hash is persisted
    (`token_hash`), and the raw token only ever leaves the console once, by
    email or in the response that generated a link. This keeps the
    org-viewer-gated list endpoint from ever exposing a usable token."""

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
