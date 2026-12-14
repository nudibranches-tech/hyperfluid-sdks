# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .check_step import CheckStep
    from .outcome import Outcome


@dataclasses.dataclass(kw_only=True)
class CheckResult(BaseModel):
    """The `CheckResult` object."""

    example: str

    outcome: Outcome

    detail: str | None = None

    step: int | None = None
    """The step (from 1) that did not pass."""

    steps: list[CheckStep] | None = None
    """Every step that ran, in order, with its request and answer; empty on a run recorded before
    steps were kept, or on a check that could not start."""
