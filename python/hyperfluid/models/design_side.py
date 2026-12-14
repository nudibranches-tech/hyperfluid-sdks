# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .capture_summary import CaptureSummary
    from .design_build import DesignBuild


@dataclasses.dataclass(kw_only=True)
class DesignSide(BaseModel):
    """One side of Change › Design: the commit and its Build's capture."""

    commit_sha: str

    build: DesignBuild | None = None

    capture: CaptureSummary | None = None
