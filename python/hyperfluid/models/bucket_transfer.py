# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .transfer_conflict import TransferConflict


@dataclasses.dataclass(kw_only=True)
class BucketTransfer(BaseModel):
    """The part of an operation only a copy or a move has."""

    destination_prefix: str
    """The folder of the destination bucket the objects are written under:
    `""` or a value ending in `/`."""

    objects_copied: int
    """The verified copies that exist at the destination, once the operation
    ended, failed or not."""

    objects_skipped: int
    """The objects left alone because one exists at the destination."""

    objects_unconfirmed: int
    """The objects a copy or a move wrote without the storage ever confirming it: their
    copies may disappear, and count in no other field. The originals were
    kept, and are to be copied or moved again."""

    on_conflict: TransferConflict

    sources_deleted: int
    """The originals a move deleted."""

    sources_kept: int
    """The originals a move could not delete, or kept because they or their
    copy changed since. Their copies were verified, and count in
    `objects_copied`."""
