# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .permission_action import PermissionAction, PermissionActionLiteral


@dataclasses.dataclass(kw_only=True)
class ToolPermission(BaseModel):
    """One tool's standing permission. `tool` is an opencode tool key (e.g. `bash`,
    `edit`, `read`)."""

    action: PermissionAction

    tool: str


class ToolPermissionParam(t.TypedDict):
    """The JSON of :class:`ToolPermission` as a dict, keyed by its JSON names: methods take either."""

    action: PermissionAction | PermissionActionLiteral

    tool: str
