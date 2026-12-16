# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_ref import ChangeRef


@dataclasses.dataclass(kw_only=True)
class StyleApplyRef(BaseModel):
    """An Apply Change, by number, with the version it writes."""

    change: ChangeRef

    version: int
