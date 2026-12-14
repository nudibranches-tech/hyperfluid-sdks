# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bounce_code import BounceCode


@dataclasses.dataclass(kw_only=True)
class ApplyBounce(BaseModel):
    """An apply sent back: why, in plain words, and the head it was at."""

    code: BounceCode

    head_sha: str

    message: str
