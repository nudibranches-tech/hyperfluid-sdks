# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AccessRequestCreatedLog(BaseModel):
    """A member opened a request."""

    kind: str
    """`permission`, `approval_rule_change`, ..."""

    organization_id: UUID

    request_id: UUID

    requester_id: UUID
    """`users.id` of the requester."""

    required_approvals: int

    rule_key: str
    """The approval rule the request resolved at creation."""

    summary: str
    """A one-line description of what is asked, built from the payload."""

    channel: str | None = None
    """How it reached the API: `console`, `cli` or `link`. Absent on an event
    written before the channel was recorded."""

    parent_request_id: UUID | None = None
    """The request this one extends (a renewal); absent for a first ask."""
