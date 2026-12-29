# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_server_choices import McpServerChoices, McpServerChoicesParam


@dataclasses.dataclass(kw_only=True)
class UpdateMcpServerBody(BaseModel):
    """The `UpdateMcpServerBody` object."""

    choices: McpServerChoices | McpServerChoicesParam

    generation: int
    """`generation` of the server as it was read. Another one is a 409."""


class UpdateMcpServerBodyParam(t.TypedDict):
    """The JSON of :class:`UpdateMcpServerBody` as a dict, keyed by its JSON names: methods take either."""

    choices: McpServerChoices | McpServerChoicesParam

    generation: int
    """`generation` of the server as it was read. Another one is a 409."""
