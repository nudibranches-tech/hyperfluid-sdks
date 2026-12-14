# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .delta_op import DeltaOp


@dataclasses.dataclass(kw_only=True)
class ScreenChange(BaseModel):
    """A screen the version adds, rewrites or removes."""

    key: str
    """The item key, for a link to it."""

    op: DeltaOp

    title: str
