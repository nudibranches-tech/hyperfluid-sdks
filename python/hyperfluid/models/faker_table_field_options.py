# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FakerTableFieldOptions(BaseModel):
    """The `FakerTableFieldOptions` object."""

    blank: float | None = None


class FakerTableFieldOptionsParam(t.TypedDict, total=False):
    """The JSON of :class:`FakerTableFieldOptions` as a dict, keyed by its JSON names: methods take either."""

    blank: float | None
