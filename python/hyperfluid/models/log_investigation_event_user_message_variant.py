# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .user_message_kind import UserMessageKind


@dataclasses.dataclass(kw_only=True)
class LogInvestigationEventUserMessageVariant(BaseModel):
    """The `LogInvestigationEventUserMessageVariant` object."""

    kind: t.Literal["user_message"] = "user_message"

    message_kind: UserMessageKind

    text: str
    """Masked, as the model sees it."""

    turn: int
