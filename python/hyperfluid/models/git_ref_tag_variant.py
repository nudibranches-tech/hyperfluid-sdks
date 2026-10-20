# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GitRefTagVariant(BaseModel):
    """Follow the highest tag matching a regex with a `version` named group."""

    pattern: str

    type: t.Literal["Tag"] = "Tag"
