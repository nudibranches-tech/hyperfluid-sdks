# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .contrast_result import ContrastResult


@dataclasses.dataclass(kw_only=True)
class ContrastReport(BaseModel):
    """The `ContrastReport` object."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "pass_": "pass",
    }

    pairs: list[ContrastResult]

    pass_: bool
