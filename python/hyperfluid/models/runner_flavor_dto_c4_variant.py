# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorDtoC4Variant(BaseModel):
    """The `RunnerFlavorDtoC4Variant` object."""

    kind: t.Literal["c4"] = "c4"


class RunnerFlavorDtoC4VariantParam(t.TypedDict):
    """The JSON of :class:`RunnerFlavorDtoC4Variant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["c4"]
