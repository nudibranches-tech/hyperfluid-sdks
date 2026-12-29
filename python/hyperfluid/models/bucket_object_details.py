# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_tag_input import BucketTagInput


@dataclasses.dataclass(kw_only=True)
class BucketObjectDetails(BaseModel):
    """The `BucketObjectDetails` object."""

    metadata: dict[str, str]
    """The object's `x-amz-meta-*` headers, without this prefix."""

    cache_control: str | None = None

    content_disposition: str | None = None

    content_encoding: str | None = None

    content_language: str | None = None

    content_type: str | None = None

    etag: str | None = None

    storage_class: str | None = None
    """Absent when the storage names none: its default class."""

    tags: list[BucketTagInput] | None = None
    """Absent when the storage did not return them, for instance because it has
    no object tags."""

    version_id: str | None = None
    """Absent on a bucket that was never versioned."""
