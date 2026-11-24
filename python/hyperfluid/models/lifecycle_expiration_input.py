# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class LifecycleExpirationInput(BaseModel):
    """ "Expire current versions" (after `days`, or on `date` at midnight UTC),
    or "remove expired delete markers": one of them per rule."""

    date: str | None = None
    """RFC 3339, midnight UTC."""

    days: int | None = None

    expired_object_delete_marker: bool | None = None


class _LifecycleExpirationInputParamRequired(t.TypedDict):
    pass


class _LifecycleExpirationInputParamOptional(t.TypedDict, total=False):
    date: str | None
    days: int | None
    expired_object_delete_marker: bool | None


class LifecycleExpirationInputParam(
    _LifecycleExpirationInputParamRequired, _LifecycleExpirationInputParamOptional
):
    """The JSON of :class:`LifecycleExpirationInput` as a dict, keyed by its JSON names: methods take either."""
