# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .code_session_action_log import CodeSessionActionLog


@dataclasses.dataclass(kw_only=True)
class AuditLogEventCodeSessionActionVariant(BaseModel):
    """A member acted on a Code session they do not own (ADR-0074): an
    environment owner deleting it, a teammate forking it. Ids and the
    action only; the actor is the enclosing request's `oauth_id`."""

    data: CodeSessionActionLog

    type: t.Literal["code_session_action"] = "code_session_action"
