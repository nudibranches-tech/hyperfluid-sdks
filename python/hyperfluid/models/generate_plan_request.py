# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class GeneratePlanRequest(BaseModel):
    """The `GeneratePlanRequest` object."""

    guidance: str | None | Unset = UNSET
    """A hint for the AI that writes the Tasks."""


class GeneratePlanRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`GeneratePlanRequest` as a dict, keyed by its JSON names: methods take either."""

    guidance: str | None
    """A hint for the AI that writes the Tasks."""
