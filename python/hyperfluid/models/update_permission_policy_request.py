# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .policy_preset import PolicyPreset
    from .tool_permission import ToolPermission


@dataclasses.dataclass(kw_only=True)
class UpdatePermissionPolicyRequest(BaseModel):
    """Update the standing permission policy. Either pass a `preset` (applied as a
    whole, `tools` ignored) or an explicit per-tool `tools` list. `Custom` is not
    a valid input preset — send `tools` instead."""

    preset: PolicyPreset | None | Unset = UNSET

    tools: list[ToolPermission] | None | Unset = UNSET
    """Explicit per-tool policy. Used when `preset` is absent."""
