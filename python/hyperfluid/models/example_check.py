# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .check_step import CheckStep
    from .outcome import Outcome


@dataclasses.dataclass(kw_only=True)
class ExampleCheck(BaseModel):
    """The Staging check of an Example."""

    outcome: Outcome

    ran_at: datetime

    ran_by: UUID

    release: int
    """The release the check ran against."""

    detail: str | None = None

    step: int | None = None
    """The step (from 1) that did not pass."""

    steps: list[CheckStep] | None = None
    """Every step that ran, with its request and answer; absent on a run recorded before steps
    were kept."""
