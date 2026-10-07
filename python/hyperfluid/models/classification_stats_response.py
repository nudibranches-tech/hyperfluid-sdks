# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ClassificationStatsResponse(BaseModel):
    """Response for classification statistics."""

    ai_classified_count: int

    classified_count: int

    confidential_count: int

    financial_count: int

    internal_count: int

    legal_count: int

    manual_classified_count: int

    pci_count: int

    phi_count: int

    pii_count: int

    public_count: int

    restricted_count: int

    total_tables: int
