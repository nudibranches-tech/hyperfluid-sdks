# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class SyncImageSourceRequest(BaseModel):
    """The `SyncImageSourceRequest` object."""

    allow_downgrade: bool | None | Unset = UNSET
    """Deploy the highest matching tag even when it is lower than the running
    one: the explicit click a downgrade needs."""


class SyncImageSourceRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`SyncImageSourceRequest` as a dict, keyed by its JSON names: methods take either."""

    allow_downgrade: bool | None
    """Deploy the highest matching tag even when it is lower than the running
    one: the explicit click a downgrade needs."""
