# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .security_decision_log_response import SecurityDecisionLogResponse


@dataclasses.dataclass(kw_only=True)
class ListSecurityDecisionsResponse(BaseModel):
    """The `ListSecurityDecisionsResponse` object."""

    logs: list[SecurityDecisionLogResponse]
