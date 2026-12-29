# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_tag_input import BucketTagInput, BucketTagInputParam


@dataclasses.dataclass(kw_only=True)
class SetBucketTagsRequest(BaseModel):
    """The tag set a bucket should hold, replacing the whole set (S3 semantics)."""

    tags: t.Sequence[BucketTagInput | BucketTagInputParam]
    """The bucket's tags, checked as the creation checks them: at most 49
    (the platform's ownership tag takes the 50th), no key under the
    reserved prefix or `aws:`, no key twice. `[]` removes them, as
    `DELETE …/tags` does."""


class SetBucketTagsRequestParam(t.TypedDict):
    """The JSON of :class:`SetBucketTagsRequest` as a dict, keyed by its JSON names: methods take either."""

    tags: t.Sequence[BucketTagInput | BucketTagInputParam]
    """The bucket's tags, checked as the creation checks them: at most 49
    (the platform's ownership tag takes the 50th), no key under the
    reserved prefix or `aws:`, no key twice. `[]` removes them, as
    `DELETE …/tags` does."""
