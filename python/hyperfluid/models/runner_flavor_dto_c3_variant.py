# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorDtoC3Variant(BaseModel):
    """The `RunnerFlavorDtoC3Variant` object."""

    kind: t.Literal["c3"] = "c3"


class RunnerFlavorDtoC3VariantParam(t.TypedDict):
    """The JSON of :class:`RunnerFlavorDtoC3Variant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["c3"]
