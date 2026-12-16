# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PublishStyle(BaseModel):
    """The `PublishStyle` object."""

    revision: int

    note: str | None | Unset = UNSET


class _PublishStyleParamRequired(t.TypedDict):
    revision: int


class PublishStyleParam(_PublishStyleParamRequired, total=False):
    """The JSON of :class:`PublishStyle` as a dict, keyed by its JSON names: methods take either."""

    note: str | None
