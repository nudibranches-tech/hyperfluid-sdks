# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .permission_action import PermissionAction


@dataclasses.dataclass(kw_only=True)
class ToolPermission(BaseModel):
    """One tool's standing permission. `tool` is an opencode tool key (e.g. `bash`,
    `edit`, `read`)."""

    action: PermissionAction

    tool: str
