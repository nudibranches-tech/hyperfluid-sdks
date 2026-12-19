# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ScopedRoleSummary(BaseModel):
    """A role a member holds on environments, for the members lists: the role, how many
    environments it applies to and the first few by name."""

    environment_count: int

    environment_names: list[str]
    """The first three, by name."""

    role_id: UUID

    role_name: str
