# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_object_lock_status import BucketObjectLockStatus
    from .bucket_option_unavailable import BucketOptionUnavailable
    from .default_retention_input import DefaultRetentionInput


@dataclasses.dataclass(kw_only=True)
class BucketObjectLockResponse(BaseModel):
    """The `BucketObjectLockResponse` object."""

    available: bool
    """Whether the default retention can be changed now."""

    managed: bool
    """Whether Hyperfluid manages this bucket's lock (it was created locked
    through Hyperfluid); a lock set outside Hyperfluid is shown, not
    changed."""

    pending: bool
    """The retention asked for differs from what the backend holds yet."""

    status: BucketObjectLockStatus

    default_retention: DefaultRetentionInput | None = None

    unavailable_reason: BucketOptionUnavailable | None = None
