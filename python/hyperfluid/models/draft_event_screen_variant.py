# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .edit_op import EditOp
    from .screen import Screen


@dataclasses.dataclass(kw_only=True)
class DraftEventScreenVariant(BaseModel):
    """A page of a feature, with its states. `screen` is absent for a remove."""

    capability: str

    id: str

    op: EditOp

    type: t.Literal["screen"] = "screen"

    screen: Screen | None = None
