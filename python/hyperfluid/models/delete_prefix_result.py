# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .object_delete_failure import ObjectDeleteFailure


@dataclasses.dataclass(kw_only=True)
class DeletePrefixResult(BaseModel):
    """What a folder delete actually did. A partial delete is reported, never
    rounded up to success."""

    deleted: int
    """Objects removed under the prefix, nested folders included."""

    failed: list[ObjectDeleteFailure]
    """Objects the store refused to delete (object lock, policy, …), at most
    the first 1000 of them."""

    failed_count: int
    """How many objects the store refused in total, listed or not."""

    prefix: str
