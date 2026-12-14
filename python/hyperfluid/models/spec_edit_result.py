# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .change_view import ChangeView


@dataclasses.dataclass(kw_only=True)
class SpecEditResult(BaseModel):
    """The `SpecEditResult` object."""

    change: ChangeView

    created: bool
    """The edits opened a new draft."""
