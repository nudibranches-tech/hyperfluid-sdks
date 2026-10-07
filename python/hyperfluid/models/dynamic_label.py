# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .dynamic_label_placeholder import DynamicLabelPlaceholder


@dataclasses.dataclass(kw_only=True)
class DynamicLabel(BaseModel):
    """Dynamic label configuration with format string and placeholders.
    The format string contains placeholders like {year}, {date}, {name} that
    get replaced with extracted values."""

    format: str
    """Format string with placeholders (e.g., "TRAVAUX/{year}/{date}-{work_name}")"""

    placeholders: list[DynamicLabelPlaceholder]
    """Placeholders to extract from the document"""
