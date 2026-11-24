# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_tag_input import BucketTagInput, BucketTagInputParam


@dataclasses.dataclass(kw_only=True)
class LifecycleFilterInput(BaseModel):
    """Which objects a rule applies to. Absent, or with nothing set, the whole
    bucket."""

    object_size_greater_than: int | None = None

    object_size_less_than: int | None = None

    prefix: str | None = None

    tags: list[BucketTagInput] | None = None


class LifecycleFilterInputParam(t.TypedDict, total=False):
    """The JSON of :class:`LifecycleFilterInput` as a dict, keyed by its JSON names: methods take either."""

    object_size_greater_than: int | None

    object_size_less_than: int | None

    prefix: str | None

    tags: t.Sequence[BucketTagInput | BucketTagInputParam]
