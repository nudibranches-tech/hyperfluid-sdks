# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ScopedBucketRequest(BaseModel):
    """The `ScopedBucketRequest` object."""

    bucket: str

    prefixes: list[str] | None = None
    """Object-key prefixes the key is confined to within `bucket`. Empty means
    the whole bucket. One grant set is written per prefix."""


class _ScopedBucketRequestParamRequired(t.TypedDict):
    bucket: str


class ScopedBucketRequestParam(_ScopedBucketRequestParamRequired, total=False):
    """The JSON of :class:`ScopedBucketRequest` as a dict, keyed by its JSON names: methods take either."""

    prefixes: list[str]
    """Object-key prefixes the key is confined to within `bucket`. Empty means
    the whole bucket. One grant set is written per prefix."""
