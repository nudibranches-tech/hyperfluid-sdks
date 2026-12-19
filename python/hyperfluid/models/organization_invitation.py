# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_mode import AccessMode
    from .invitation_access_summary import InvitationAccessSummary
    from .invitation_delivery import InvitationDelivery
    from .invitation_email_status import InvitationEmailStatus
    from .invitation_kind import InvitationKind


@dataclasses.dataclass(kw_only=True)
class OrganizationInvitation(BaseModel):
    """An invitation row as returned to API callers.

    The token itself is deliberately absent: only its SHA-256 hash is persisted
    (`token_hash`), and the raw token only ever leaves the console once, by
    email or in the response that generated a link. This keeps the
    org-viewer-gated list endpoint from ever exposing a usable token."""

    created_at: datetime

    email: str

    email_status: InvitationEmailStatus

    expires_at: datetime

    id: UUID

    organization_id: UUID

    status: str

    access_mode: AccessMode | None = None

    access_summary: InvitationAccessSummary | None = None

    delivery: InvitationDelivery | None = None

    email_error: str | None = None
    """Why the latest attempt failed, set only when `email_status` is `failed`."""

    email_last_attempt_at: datetime | None = None
    """When the invitation e-mail was last attempted, `None` before any attempt."""

    invited_by: UUID | None = None
    """`None` for invitations sent by the platform cockpit, whose admins are
    not console users."""

    kind: InvitationKind | None = None

    link_generated_at: datetime | None = None
    """When a shareable link was last generated for this invitation."""

    link_generated_by: str | None = None
    """Who last generated a shareable link: the console user's email, or the
    platform label for owner invitations (the admin is logged by the cockpit)."""

    responded_at: datetime | None = None

    role_id: UUID | None = None
