# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .sensitivity_level import SensitivityLevel


@dataclasses.dataclass(kw_only=True)
class TableClassificationResponse(BaseModel):
    """Response for a table classification."""

    ai_generated: bool

    classified_at: datetime

    compliance_tags: list[str]

    created_at: datetime

    data_dock_id: UUID

    id: UUID

    organization_id: UUID

    sensitivity: SensitivityLevel

    table_fqdn: str

    updated_at: datetime

    ai_confidence: float | None = None

    ai_reasoning: str | None = None

    classified_by: UUID | None = None
