# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_classification_result_response import AiClassificationResultResponse


@dataclasses.dataclass(kw_only=True)
class AiClassifyResponseBody(BaseModel):
    """Response for AI classification operation."""

    classified_count: int

    failed_count: int

    results: list[AiClassificationResultResponse]
