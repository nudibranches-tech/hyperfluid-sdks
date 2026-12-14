# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .progress_step import ProgressStep


@dataclasses.dataclass(kw_only=True)
class ProgressEventStepsVariant(BaseModel):
    """The steps still to come, in order: the ones not begun yet are replaced by these."""

    steps: list[ProgressStep]

    type: t.Literal["steps"] = "steps"
