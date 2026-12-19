# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .assignment_scope_view import AssignmentScopeView


@dataclasses.dataclass(kw_only=True)
class AssignmentView(BaseModel):
    """The `AssignmentView` object."""

    by_platform: bool
    """A platform administrator put it there."""

    from_legacy: bool
    """Converted from a legacy `role_id` by an edit."""

    role_id: UUID

    role_name: str

    scope: AssignmentScopeView

    added_by: UUID | None = None
    """Who put the role there (the earliest author when the rows of its environments differ)."""
