# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LogInvestigationEventReconnectVariant(BaseModel):
    """The server closes a stream after its configured lifetime; the client
    resumes after `after_seq`."""

    after_seq: int

    kind: t.Literal["reconnect"] = "reconnect"
