# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_object import BucketObject


@dataclasses.dataclass(kw_only=True)
class BucketObjectListing(BaseModel):
    """The `BucketObjectListing` object."""

    common_prefixes: list[str]
    """Folder-like prefixes returned when listing with `delimiter=/`."""

    is_truncated: bool

    objects: list[BucketObject]

    prefix: str

    continuation_token: str | None = None
