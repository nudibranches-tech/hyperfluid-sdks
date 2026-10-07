# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ResultsPage(BaseModel):
    """The `ResultsPage` object."""

    has_more: bool

    rows: list[list[t.Any]]

    total_rows: int
