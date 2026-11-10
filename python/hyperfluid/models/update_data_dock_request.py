# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .update_data_dock_request_kind import (
        UpdateDataDockRequestKind,
        UpdateDataDockRequestKindParam,
    )


@dataclasses.dataclass(kw_only=True)
class UpdateDataDockRequest(BaseModel):
    """The `UpdateDataDockRequest` object."""

    description: str | None | Unset = UNSET

    kind: UpdateDataDockRequestKind | UpdateDataDockRequestKindParam | None | Unset = (
        UNSET
    )

    refresh_interval: int | None | Unset = UNSET


class UpdateDataDockRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateDataDockRequest` as a dict, keyed by its JSON names: methods take either."""

    description: str | None

    kind: UpdateDataDockRequestKind | UpdateDataDockRequestKindParam | None

    refresh_interval: int | None
