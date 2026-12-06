# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .log_investigation_result import LogInvestigationResult


@dataclasses.dataclass(kw_only=True)
class LogInvestigationEventResultVariant(BaseModel):
    """The `LogInvestigationEventResultVariant` object."""

    kind: t.Literal["result"] = "result"

    result: LogInvestigationResult
