# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .mcp_caller_kind import McpCallerKind


@dataclasses.dataclass(kw_only=True)
class McpCaller(BaseModel):
    """Whose credential made the calls."""

    id: UUID
    """The key's id, or the subject of the service account. Filter by it with `caller`."""

    kind: McpCallerKind

    name: str | None = None
    """Absent once the key or the account is gone."""

    person: str | None = None
    """The person the key acts for, or who made it."""
