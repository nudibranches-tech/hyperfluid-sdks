# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .explain_verdict_dto import ExplainVerdictDto


@dataclasses.dataclass(kw_only=True)
class ExplainEgressResponse(BaseModel):
    """The `ExplainEgressResponse` object."""

    destination: str

    verdict: ExplainVerdictDto
