# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .person_name import PersonName


@dataclasses.dataclass(kw_only=True)
class HoldersSummary(BaseModel):
    """Who already holds what is asked on the scope."""

    direct: int
    """Members holding it only through a grant of their own."""

    via_group: int
    """Members holding it only through a group."""

    via_role: int
    """Members holding it through a role binding (an organization-wide role
    included), each counted once."""

    names: list[PersonName] | None = None
    """Their names, only for a viewer who holds `grant:read` on the scope."""
