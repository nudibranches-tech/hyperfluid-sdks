# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class UpdateContextProviderBody(BaseModel):
    """Request to update a context provider."""

    config: t.Any = None

    enabled: bool | None | Unset = UNSET

    name: str | None | Unset = UNSET

    sync_interval_seconds: int | None | Unset = UNSET


class UpdateContextProviderBodyParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateContextProviderBody` as a dict, keyed by its JSON names: methods take either."""

    config: t.Any

    enabled: bool | None

    name: str | None

    sync_interval_seconds: int | None
