# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ImportApiExtraFilter(BaseModel):
    """Filter on a field within the `extra` JSON object returned by the Import API."""

    field: str
    """Key within `extra` to filter on (e.g. "rubrique_parent_title")"""

    value: str
    """Expected string value"""
