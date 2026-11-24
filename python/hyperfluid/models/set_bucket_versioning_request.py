# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_versioning_request_status import (
        BucketVersioningRequestStatus,
        BucketVersioningRequestStatusLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class SetBucketVersioningRequest(BaseModel):
    """The `SetBucketVersioningRequest` object."""

    status: BucketVersioningRequestStatus | BucketVersioningRequestStatusLiteral


class SetBucketVersioningRequestParam(t.TypedDict):
    """The JSON of :class:`SetBucketVersioningRequest` as a dict, keyed by its JSON names: methods take either."""

    status: BucketVersioningRequestStatus | BucketVersioningRequestStatusLiteral
