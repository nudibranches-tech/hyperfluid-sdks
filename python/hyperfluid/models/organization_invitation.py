# this file is @generated
from __future__ import annotations

import dataclasses
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OrganizationInvitation(BaseModel):
    """An invitation row as returned to API callers.

    The token itself is deliberately absent: only its SHA-256 hash is persisted
    (`token_hash`), and the raw token is delivered to the invitee by email. This
    keeps the org-viewer-gated list endpoint from ever exposing a usable token."""

    created_at: datetime

    email: str

    expires_at: datetime

    id: UUID

    organization_id: UUID

    status: str

    invited_by: UUID | None = None
    """`None` for owner-bootstrap invitations sent by the platform cockpit,
    whose admins are not console users."""

    responded_at: datetime | None = None

    role_id: UUID | None = None
