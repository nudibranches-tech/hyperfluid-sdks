# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_tag_input import BucketTagInput


@dataclasses.dataclass(kw_only=True)
class BucketTagsView(BaseModel):
    """A bucket's tags. `wanted` is never substituted for `applied`: a tag the
    spec asks for and the backend does not hold yet is shown as such."""

    managed: bool
    """Whether Hyperfluid manages the bucket's tags (the spec holds them)."""

    applied: list[BucketTagInput] | None = None
    """The tags the backend holds, as the operator last read them back, the
    platform's ownership tag left out. Absent: not read back yet, or the
    backend cannot say."""

    wanted: list[BucketTagInput] | None = None
    """The tags the bucket's spec asks for. Absent: Hyperfluid does not
    manage the bucket's tags (any it holds were set outside Hyperfluid)."""
