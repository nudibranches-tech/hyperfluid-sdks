# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class AutoSuspendInput(BaseModel):
    """Idle auto-suspend policy."""

    enabled: bool | None = None

    idle_minutes: int | None = None


class AutoSuspendInputParam(t.TypedDict, total=False):
    """The JSON of :class:`AutoSuspendInput` as a dict, keyed by its JSON names: methods take either."""

    enabled: bool

    idle_minutes: int
