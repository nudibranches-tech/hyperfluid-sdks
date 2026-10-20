# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .virtual_machine_user_response import VirtualMachineUserResponse


@dataclasses.dataclass(kw_only=True)
class VirtualMachineUsersPage(BaseModel):
    """One page of a VM's guest users, plus the total matching the same filters so
    the console can render a page count."""

    data: list[VirtualMachineUserResponse]

    limit: int

    page: int

    total: int
    """Rows matching the filters across every page."""
