# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_option_unavailable import BucketOptionUnavailable
    from .bucket_versioning_setting import BucketVersioningSetting
    from .bucket_versioning_status import BucketVersioningStatus


@dataclasses.dataclass(kw_only=True)
class BucketVersioningResponse(BaseModel):
    """The `BucketVersioningResponse` object."""

    available: bool
    """Whether versioning can be changed on this bucket."""

    status: BucketVersioningStatus

    noncurrent_bytes: int | None = None
    """Bytes held by versions that are no longer the current one, as of the
    last usage sweep. Absent while no recent reading exists."""

    pending: BucketVersioningSetting | None = None

    unavailable_reason: BucketOptionUnavailable | None = None
