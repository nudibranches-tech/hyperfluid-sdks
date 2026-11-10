# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorDtoC8Variant(BaseModel):
    """The `RunnerFlavorDtoC8Variant` object."""

    kind: t.Literal["c8"] = "c8"


class RunnerFlavorDtoC8VariantParam(t.TypedDict):
    """The JSON of :class:`RunnerFlavorDtoC8Variant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["c8"]
