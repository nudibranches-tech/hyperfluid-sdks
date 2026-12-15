# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class KeptEdit(BaseModel):
    """The `KeptEdit` object."""

    id: str
    """The proposed edit (`p1`, `p2`…)."""

    body: t.Any = None
    """The item as the person rewrote it ("Edit"); absent, as the Builder wrote it."""


class _KeptEditParamRequired(t.TypedDict):
    id: str
    """The proposed edit (`p1`, `p2`…)."""


class KeptEditParam(_KeptEditParamRequired, total=False):
    """The JSON of :class:`KeptEdit` as a dict, keyed by its JSON names: methods take either."""

    body: t.Any
    """The item as the person rewrote it ("Edit"); absent, as the Builder wrote it."""
