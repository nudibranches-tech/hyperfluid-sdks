# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .bucket_transfer_result import BucketTransferResult


@dataclasses.dataclass(kw_only=True)
class BucketTransferLog(BaseModel):
    """A copy or a move of selected objects. It counts them, and never lists their keys."""

    actor: str
    """The principal behind the operation as `<kind>:<console id>`, as
    `ArchiveTransferLog.actor`."""

    bucket_name: str
    """The bucket the objects are read from."""

    destination_bucket_name: str

    destination_prefix: str
    """The folder they are written under; `""` for the root of the bucket."""

    entry_count: int
    """The objects and folders the principal selected."""

    harbor_id: UUID

    on_conflict: str
    """`fail`, `skip` or `overwrite`."""

    operation_id: UUID

    organization_id: UUID

    result: BucketTransferResult

    error_code: str | None = None
    """Why it failed, or what a completed one left undone."""

    objects_copied: int | None = None
    """The counts below are set once the operation ended."""

    objects_skipped: int | None = None

    objects_unconfirmed: int | None = None
    """The objects a copy or a move wrote without the storage confirming it. Their
    originals were kept, and they count in none of the above."""

    sources_deleted: int | None = None

    sources_kept: int | None = None
