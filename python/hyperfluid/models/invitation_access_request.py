# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .invitation_role_assignment import (
        InvitationRoleAssignment,
        InvitationRoleAssignmentParam,
    )


@dataclasses.dataclass(kw_only=True)
class InvitationAccessRequest(BaseModel):
    """What an invitation gives, as the client writes it."""

    allow_empty: bool | None = None
    """Must be true to send no role and no group: an invitation that gives nothing is a
    member with no access."""

    assignments: (
        t.Sequence[InvitationRoleAssignment | InvitationRoleAssignmentParam] | None
    ) = None
    """At most 20; a role appears at most once."""

    group_ids: list[UUID] | None = None
    """At most 20 groups of the organization."""


class InvitationAccessRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`InvitationAccessRequest` as a dict, keyed by its JSON names: methods take either."""

    allow_empty: bool
    """Must be true to send no role and no group: an invitation that gives nothing is a
    member with no access."""

    assignments: t.Sequence[InvitationRoleAssignment | InvitationRoleAssignmentParam]
    """At most 20; a role appears at most once."""

    group_ids: list[UUID]
    """At most 20 groups of the organization."""
