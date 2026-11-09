# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorDtoSVariant(BaseModel):
    """The `RunnerFlavorDtoSVariant` object."""

    kind: t.Literal["s"] = "s"


class RunnerFlavorDtoSVariantParam(t.TypedDict):
    """The JSON of :class:`RunnerFlavorDtoSVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["s"]
