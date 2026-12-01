# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PlacementEditDto(BaseModel):
    """`placement` in a workload's patch body."""

    group: str | None | Unset = UNSET
    """The placement group to move to at the next restart; `shared-pool` for
    the shared pool. `null` (or blank) goes back to the defaults."""


class PlacementEditDtoParam(t.TypedDict, total=False):
    """The JSON of :class:`PlacementEditDto` as a dict, keyed by its JSON names: methods take either."""

    group: str | None
    """The placement group to move to at the next restart; `shared-pool` for
    the shared pool. `null` (or blank) goes back to the defaults."""
