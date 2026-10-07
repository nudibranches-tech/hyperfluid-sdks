# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class DynamicLabelPlaceholder(BaseModel):
    """Placeholder definition for dynamic labels.
    Used to extract variable parts from documents (dates, names, etc.)"""

    format: str
    """Expected format (e.g., "YYYY", "YYMMDD", "Texte en majuscules")"""

    id: str
    """Unique identifier for this placeholder (e.g., "year", "employee_name")"""

    source: str
    """Instructions for the LLM on how to extract this value from the document"""

    rules: list[str] | None = None
    """Validation rules for the extracted value"""
