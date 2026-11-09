# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NextflowHeadRequest(BaseModel):
    """Head pod sizing. `None` fields resolve to the platform default."""

    cpu: str | None = None

    memory: str | None = None


class NextflowHeadRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`NextflowHeadRequest` as a dict, keyed by its JSON names: methods take either."""

    cpu: str | None

    memory: str | None
