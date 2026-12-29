# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .mcp_server_choices import McpServerChoices, McpServerChoicesParam


@dataclasses.dataclass(kw_only=True)
class EnableMcpServerBody(BaseModel):
    """The `EnableMcpServerBody` object."""

    entry: str
    """The catalog entry."""

    choices: McpServerChoices | McpServerChoicesParam | None = None

    name: str | None | Unset = UNSET
    """The server's name, for good: it is in its address and in key scopes. The
    entry's when absent."""


class _EnableMcpServerBodyParamRequired(t.TypedDict):
    entry: str
    """The catalog entry."""


class EnableMcpServerBodyParam(_EnableMcpServerBodyParamRequired, total=False):
    """The JSON of :class:`EnableMcpServerBody` as a dict, keyed by its JSON names: methods take either."""

    choices: McpServerChoices | McpServerChoicesParam

    name: str | None
    """The server's name, for good: it is in its address and in key scopes. The
    entry's when absent."""
