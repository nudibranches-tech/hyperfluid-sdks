# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_session_condition_dto import CodeSessionConditionDto
    from .code_unregistered_state import CodeUnregisteredState


@dataclasses.dataclass(kw_only=True)
class CodeUnregisteredDto(BaseModel):
    """A session of the caller's without a console id: still waiting for the
    operator to register it, or refused (an owner it does not resolve, a CR
    outside its environment's namespace…). It is addressed by its CR name under
    `/sessions/by-name/{name}`, for deletion and, once refused, retry only."""

    conditions: list[CodeSessionConditionDto]

    recent: bool
    """Its last activity is under two minutes old (the server's clock): a
    pending one is worth polling for."""

    retry_pending: bool
    """A retry was requested and the operator has not acted on it yet (for
    at most two minutes)."""

    state: CodeUnregisteredState

    message: str | None = None
    """What the operator reported, when it wrote something."""
