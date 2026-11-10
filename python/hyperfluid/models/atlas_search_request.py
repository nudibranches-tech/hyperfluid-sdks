# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AtlasSearchRequest(BaseModel):
    """The `AtlasSearchRequest` object."""

    query: str

    kind: str | None | Unset = UNSET
    """Filter before ranking and limiting results."""

    limit: int | None | Unset = UNSET

    locale: str | None | Unset = UNSET

    persona: str | None | Unset = UNSET

    service: str | None | Unset = UNSET


class _AtlasSearchRequestParamRequired(t.TypedDict):
    query: str


class AtlasSearchRequestParam(_AtlasSearchRequestParamRequired, total=False):
    """The JSON of :class:`AtlasSearchRequest` as a dict, keyed by its JSON names: methods take either."""

    kind: str | None
    """Filter before ranking and limiting results."""

    limit: int | None

    locale: str | None

    persona: str | None

    service: str | None
