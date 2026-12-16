# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .style_token import StyleToken


@dataclasses.dataclass(kw_only=True)
class ContrastPair(BaseModel):
    """The `ContrastPair` object."""

    bg: StyleToken

    fg: StyleToken

    min: float
