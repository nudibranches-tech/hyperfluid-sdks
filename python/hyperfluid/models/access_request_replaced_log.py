# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestReplacedLog(BaseModel):
    """The requester replaced an open request with a new one (ADR-0077 cycle 2,
    B10). The old request is closed `cancelled`; nothing approved on it carries
    over. Reasons are free text and are not copied here."""

    approvals_discarded: int
    """Approvals the old request had when it was closed."""

    new_summary: str
    """What the new request asks, in one line."""

    old_summary: str
    """What the old request asked, in one line."""

    organization_id: UUID

    replaced_by: UUID
    """The request that took its place."""

    request_id: UUID
    """The request that was closed."""

    requester_id: UUID
