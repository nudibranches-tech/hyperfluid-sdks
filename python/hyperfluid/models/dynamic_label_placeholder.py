# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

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


class _DynamicLabelPlaceholderParamRequired(t.TypedDict):
    format: str
    """Expected format (e.g., "YYYY", "YYMMDD", "Texte en majuscules")"""

    id: str
    """Unique identifier for this placeholder (e.g., "year", "employee_name")"""

    source: str
    """Instructions for the LLM on how to extract this value from the document"""


class DynamicLabelPlaceholderParam(_DynamicLabelPlaceholderParamRequired, total=False):
    """The JSON of :class:`DynamicLabelPlaceholder` as a dict, keyed by its JSON names: methods take either."""

    rules: list[str]
    """Validation rules for the extracted value"""
