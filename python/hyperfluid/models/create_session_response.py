# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .session_workspace import SessionWorkspace


@dataclasses.dataclass(kw_only=True)
class CreateSessionResponse(BaseModel):
    """The `CreateSessionResponse` object."""

    catalog_id: str

    id: str
    """Opencode session id (forwarded verbatim from the upstream response).
    Named `id` so the frontend's `AgentSession` shape lines up with both
    this create response and the normalized session list."""

    workspace: SessionWorkspace | None = None
