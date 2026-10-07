# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AiClassifyRequestBody(BaseModel):
    """Request for AI classification."""

    data_dock_id: UUID

    table_fqdns: list[str]
    """List of fully qualified table names to classify"""

    model_name: str | None | Unset = UNSET
    """Optional model name (defaults to org's configured model)"""
