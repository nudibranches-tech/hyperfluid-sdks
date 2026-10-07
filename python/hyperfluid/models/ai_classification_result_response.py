# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sensitivity_level import SensitivityLevel


@dataclasses.dataclass(kw_only=True)
class AiClassificationResultResponse(BaseModel):
    """Response for AI classification result."""

    compliance_tags: list[str]

    confidence: float

    reasoning: str

    sensitivity: SensitivityLevel

    table_fqdn: str
