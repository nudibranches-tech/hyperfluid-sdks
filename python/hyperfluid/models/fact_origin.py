# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .fact_source import FactSource


@dataclasses.dataclass(kw_only=True)
class FactOrigin(BaseModel):
    """Where a fact comes from: a file and its line, a release, the template, the platform."""

    source: FactSource

    detail: str | None = None
    """The template's name, or the release's number."""

    line: int | None = None
    """1-based."""

    path: str | None = None
    """From the repository root."""
