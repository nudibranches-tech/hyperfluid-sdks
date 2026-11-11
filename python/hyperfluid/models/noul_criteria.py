# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NoulCriteria(BaseModel):
    """The `NoulCriteria` object."""

    false: t.Any = None
    """What counts as no."""

    true: t.Any = None
    """What counts as yes."""


class NoulCriteriaParam(t.TypedDict, total=False):
    """The JSON of :class:`NoulCriteria` as a dict, keyed by its JSON names: methods take either."""

    false: t.Any
    """What counts as no."""

    true: t.Any
    """What counts as yes."""
