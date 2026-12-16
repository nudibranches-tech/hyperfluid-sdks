# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .style_token import StyleToken


@dataclasses.dataclass(kw_only=True)
class ContrastResult(BaseModel):
    """The `ContrastResult` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "pass_": "pass",
    }

    bg: StyleToken

    fg: StyleToken

    min: float

    pass_: bool

    ratio: float
    """Floored to two decimals."""
