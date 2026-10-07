# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .policy_preset import PolicyPreset
    from .tool_permission import ToolPermission


@dataclasses.dataclass(kw_only=True)
class PermissionPolicyView(BaseModel):
    """The current standing permission policy of a workstation's opencode agent,
    read from `~/.config/opencode/opencode.json` via opencode's own config API."""

    allow_all: bool
    """True when the global policy is the bare string `"allow"` — every tool
    runs without a prompt. When true, `tools` is empty."""

    preset: PolicyPreset

    tools: list[ToolPermission]
    """Per-tool actions for the known tool set, sorted by tool name. Empty when
    `allow_all` is true."""
