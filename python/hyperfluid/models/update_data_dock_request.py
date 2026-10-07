# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .update_data_dock_request_kind import UpdateDataDockRequestKind


@dataclasses.dataclass(kw_only=True)
class UpdateDataDockRequest(BaseModel):
    """The `UpdateDataDockRequest` object."""

    description: str | None | Unset = UNSET

    kind: UpdateDataDockRequestKind | None | Unset = UNSET

    refresh_interval: int | None | Unset = UNSET
