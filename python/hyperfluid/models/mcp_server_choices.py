# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .mcp_limits import McpLimits, McpLimitsParam


@dataclasses.dataclass(kw_only=True)
class McpServerChoices(BaseModel):
    """What a server offers to the organization's agents. Neither field set means
    no tool."""

    all_approved_tools: bool | None = None
    """Every approved tool, those approved later too. Not together with `tools`."""

    limits: McpLimits | McpLimitsParam | None | Unset = UNSET

    tools: list[str] | None = None
    """Names of approved tools."""


class McpServerChoicesParam(t.TypedDict, total=False):
    """The JSON of :class:`McpServerChoices` as a dict, keyed by its JSON names: methods take either."""

    all_approved_tools: bool
    """Every approved tool, those approved later too. Not together with `tools`."""

    limits: McpLimits | McpLimitsParam | None

    tools: list[str]
    """Names of approved tools."""
