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


class GitRefBranchVariantParam(t.TypedDict):
    """The JSON of :class:`GitRefBranchVariant` as a dict, keyed by its JSON names: methods take either."""

    name: str

    type: t.Literal["Branch"]
