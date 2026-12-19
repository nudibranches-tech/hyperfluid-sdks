# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .invitation_environment_ref import InvitationEnvironmentRef
    from .scope_kind import ScopeKind


@dataclasses.dataclass(kw_only=True)
class AssignmentScopeView(BaseModel):
    """The `AssignmentScopeView` object."""

    environments: list[InvitationEnvironmentRef]
    """Every environment of the assignment; empty for the whole organization."""

    type: ScopeKind
