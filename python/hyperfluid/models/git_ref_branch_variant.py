# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class GitRefBranchVariant(BaseModel):
    """Follow the head of a branch."""

    name: str

    type: t.Literal["Branch"] = "Branch"
