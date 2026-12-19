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
class UpdatedInvitationAccess(BaseModel):
    """The answer of an edit of a pending invitation's access.

    `invite_url` is the new link of a `link` invitation whose token was rotated because the
    edit widened it, and only when the editor may hand out every row of the result."""

    created_at: datetime

    email: str

    email_status: InvitationEmailStatus

    expires_at: datetime

    id: UUID

    organization_id: UUID

    status: str

    token_rotated: bool
    """The token changed: a link shared before no longer works."""

    widened: bool
    """A row, an environment or a group was added."""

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

    invite_url: str | None = None
