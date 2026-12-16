# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ImportStyle(BaseModel):
    """The `ImportStyle` object."""

    document: t.Any
    """A DTCG document."""

    revision: int


class ImportStyleParam(t.TypedDict):
    """The JSON of :class:`ImportStyle` as a dict, keyed by its JSON names: methods take either."""

    document: t.Any
    """A DTCG document."""

    revision: int
