# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_object_version import BucketObjectVersion


@dataclasses.dataclass(kw_only=True)
class BucketObjectVersionListing(BaseModel):
    """The `BucketObjectVersionListing` object."""

    common_prefixes: list[str]
    """Folder-like prefixes returned when listing with `delimiter=/`."""

    is_truncated: bool

    prefix: str

    versions: list[BucketObjectVersion]
    """By key, newest first within a key."""

    next_key_marker: str | None = None
    """Pass both markers back to read the next page."""

    next_version_id_marker: str | None = None
