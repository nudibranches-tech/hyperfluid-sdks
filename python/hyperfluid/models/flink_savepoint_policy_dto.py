# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FlinkSavepointPolicyDto(BaseModel):
    """The `FlinkSavepointPolicyDto` object."""

    interval_minutes: int | None = None

    retention: int | None = None


class FlinkSavepointPolicyDtoParam(t.TypedDict, total=False):
    """The JSON of :class:`FlinkSavepointPolicyDto` as a dict, keyed by its JSON names: methods take either."""

    interval_minutes: int | None

    retention: int | None
