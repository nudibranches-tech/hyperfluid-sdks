# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_mode import AccessMode
    from .assignment_view import AssignmentView
    from .group_view import GroupView


@dataclasses.dataclass(kw_only=True)
class InvitationAccessView(BaseModel):
    """Everything the editor needs to show and change the access of a pending invitation."""

    assignments: list[AssignmentView]

    groups: list[GroupView]

    mode: AccessMode

    legacy_role_id: UUID | None = None
    """The `role_id` of a legacy invitation."""
