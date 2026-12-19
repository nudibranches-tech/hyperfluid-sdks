# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .access_mode import AccessMode
    from .summary_role import SummaryRole


@dataclasses.dataclass(kw_only=True)
class InvitationAccessSummary(BaseModel):
    """What an invitation will give, for the list and the public preview."""

    group_count: int

    mode: AccessMode

    roles: list[SummaryRole]

    group_names: list[str] | None = None
    """Every group, by name: at most `MAX_GROUPS`. Empty on the public preview."""
