# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class RunnerFlavorDtoXlVariant(BaseModel):
    """The `RunnerFlavorDtoXlVariant` object."""

    kind: t.Literal["xl"] = "xl"


class RunnerFlavorDtoXlVariantParam(t.TypedDict):
    """The JSON of :class:`RunnerFlavorDtoXlVariant` as a dict, keyed by its JSON names: methods take either."""

    kind: t.Literal["xl"]
