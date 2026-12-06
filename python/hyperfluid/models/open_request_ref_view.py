# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .request_state import RequestState


@dataclasses.dataclass(kw_only=True)
class OpenRequestRefView(BaseModel):
    """Your own open request for the access a check asks about."""

    approvals: int
    """Approvals recorded so far."""

    id: UUID

    required: int
    """Approvals the rule asks for now."""

    state: RequestState
