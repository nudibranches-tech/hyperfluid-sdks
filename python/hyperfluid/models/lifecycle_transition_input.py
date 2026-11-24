# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LifecycleTransitionInput(BaseModel):
    """ "Move current versions" to another storage class of the zone."""

    storage_class: str

    date: str | None = None
    """RFC 3339, midnight UTC."""

    days: int | None = None


class _LifecycleTransitionInputParamRequired(t.TypedDict):
    storage_class: str


class _LifecycleTransitionInputParamOptional(t.TypedDict, total=False):
    date: str | None
    days: int | None


class LifecycleTransitionInputParam(
    _LifecycleTransitionInputParamRequired, _LifecycleTransitionInputParamOptional
):
    """The JSON of :class:`LifecycleTransitionInput` as a dict, keyed by its JSON names: methods take either."""
