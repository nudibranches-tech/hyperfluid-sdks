# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .archive_selection import ArchiveSelection, ArchiveSelectionParam
    from .transfer_conflict import TransferConflict, TransferConflictLiteral
    from .transfer_operation import TransferOperation, TransferOperationLiteral


@dataclasses.dataclass(kw_only=True)
class TransferObjectsRequest(BaseModel):
    """The `TransferObjectsRequest` object."""

    destination_bucket_name: str
    """A bucket of the same environment and storage zone; may be the same
    bucket."""

    operation: TransferOperation | TransferOperationLiteral

    selection: ArchiveSelection | ArchiveSelectionParam

    destination_prefix: str | None = None
    """The folder the objects are written under: empty (the bucket's root) or
    ending in `/`."""

    on_conflict: TransferConflict | TransferConflictLiteral | None = None


class _TransferObjectsRequestParamRequired(t.TypedDict):
    destination_bucket_name: str
    """A bucket of the same environment and storage zone; may be the same
    bucket."""

    operation: TransferOperation | TransferOperationLiteral

    selection: ArchiveSelection | ArchiveSelectionParam


class TransferObjectsRequestParam(_TransferObjectsRequestParamRequired, total=False):
    """The JSON of :class:`TransferObjectsRequest` as a dict, keyed by its JSON names: methods take either."""

    destination_prefix: str
    """The folder the objects are written under: empty (the bucket's root) or
    ending in `/`."""

    on_conflict: TransferConflict | TransferConflictLiteral
