# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .assignee_kind import AssigneeKind
    from .product_role import ProductRole


@dataclasses.dataclass(kw_only=True)
class Assignee(BaseModel):
    """Who must act: a person, a team, a role (with the team that holds it), or the AI on behalf of a
    person."""

    kind: AssigneeKind

    id: UUID | None = None
    """The user or the group."""

    on_behalf_of: UUID | None = None
    """The person the AI works for."""

    role: ProductRole | None = None
