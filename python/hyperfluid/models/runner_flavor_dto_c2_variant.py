# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorDtoC2Variant(BaseModel):
    """The `RunnerFlavorDtoC2Variant` object."""

    kind: t.Literal["c2"] = "c2"


class RunnerFlavorDtoC2VariantParam(t.TypedDict):
    """The JSON of :class:`RunnerFlavorDtoC2Variant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["c2"]
