# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .build_step import BuildStep


@dataclasses.dataclass(kw_only=True)
class LogSection(BaseModel):
    """Where a job's output sits in the Build's kept log."""

    line: int
    """The first line (from 1) of the section."""

    lines: int
    """How many lines it holds."""

    step: BuildStep

    part: str | None = None
    """The Part whose tests the section holds, in a Build of several Parts."""
