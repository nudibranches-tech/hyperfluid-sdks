# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .progress_step import ProgressStep


@dataclasses.dataclass(kw_only=True)
class ProgressEventStepVariant(BaseModel):
    """A step begins: the steps before it are done."""

    step: ProgressStep

    type: t.Literal["step"] = "step"
