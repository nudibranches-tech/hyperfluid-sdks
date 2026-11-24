# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class NoncurrentVersionTransitionInput(BaseModel):
    """ "Move previous versions" to another storage class of the zone."""

    storage_class: str

    newer_noncurrent_versions: int | None = None

    noncurrent_days: int | None = None


class _NoncurrentVersionTransitionInputParamRequired(t.TypedDict):
    storage_class: str


class NoncurrentVersionTransitionInputParam(
    _NoncurrentVersionTransitionInputParamRequired, total=False
):
    """The JSON of :class:`NoncurrentVersionTransitionInput` as a dict, keyed by its JSON names: methods take either."""

    newer_noncurrent_versions: int | None

    noncurrent_days: int | None
