# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .invitation_scope import InvitationScope, InvitationScopeParam


@dataclasses.dataclass(kw_only=True)
class InvitationRoleAssignment(BaseModel):
    """The `InvitationRoleAssignment` object."""

    role_id: UUID

    scope: InvitationScope | InvitationScopeParam


class InvitationRoleAssignmentParam(t.TypedDict):
    """The JSON of :class:`InvitationRoleAssignment` as a dict, keyed by its JSON names: methods take either."""

    role_id: UUID

    scope: InvitationScope | InvitationScopeParam
