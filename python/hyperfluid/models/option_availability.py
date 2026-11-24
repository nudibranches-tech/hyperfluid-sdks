# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_option_unavailable import BucketOptionUnavailable


@dataclasses.dataclass(kw_only=True)
class OptionAvailability(BaseModel):
    """Whether an option can be set on a bucket of a zone, and why not."""

    available: bool

    unavailable_reason: BucketOptionUnavailable | None = None
