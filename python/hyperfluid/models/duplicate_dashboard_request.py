# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class DuplicateDashboardRequest(BaseModel):
    """The `DuplicateDashboardRequest` object."""

    name: str | None | Unset = UNSET
    """Name for the copy; defaults to "Copy of <name>"."""


class DuplicateDashboardRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`DuplicateDashboardRequest` as a dict, keyed by its JSON names: methods take either."""

    name: str | None
    """Name for the copy; defaults to "Copy of <name>"."""
