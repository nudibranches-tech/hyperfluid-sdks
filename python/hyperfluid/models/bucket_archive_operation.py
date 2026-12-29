# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from datetime import datetime
from uuid import UUID

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .archive_file_type import ArchiveFileType
    from .archive_operation_status import ArchiveOperationStatus
    from .archive_operation_type import ArchiveOperationType
    from .archive_selection import ArchiveSelection
    from .bucket_transfer import BucketTransfer
    from .deduping_strategy import DedupingStrategy


@dataclasses.dataclass(kw_only=True)
class BucketArchiveOperation(BaseModel):
    """The `BucketArchiveOperation` object."""

    bucket_name: str
    """The bucket the operation acts on: export source / import target."""

    bytes_done: int
    """The source bytes the running attempt has read."""

    created_at: datetime

    destination_bucket_name: str
    """The staging bucket holding the archive object: export destination / import source.
    For a copy or a move, the bucket the objects are written into."""

    destination_is_transit: bool
    """Whether the archive object lives in the environment's transit bucket."""

    file_name: str
    """The name of the archive file; `copy` or `move` for a copy or a move,
    which has none"""

    file_type: ArchiveFileType

    harbor_id: UUID
    """The Harbor owning both the operated bucket and the staging bucket."""

    id: UUID

    objects_done: int
    """The objects the running attempt has written."""

    operation_type: ArchiveOperationType

    organization_id: UUID

    status: ArchiveOperationStatus

    strip_prefix: bool
    """Whether to strip the prefix from file paths when creating the archive (export only)"""

    updated_at: datetime

    bytes_total: int | None = None
    """The source bytes the running attempt will read, once its listing is done."""

    completed_at: datetime | None = None

    deduping_strategy: DedupingStrategy | None = None

    error_code: str | None = None
    """Stable machine-readable failure code, for clients to translate. On a
    `completed` export it is a warning about the archive, which can be
    downloaded: files were deleted meanwhile and are not in it, or it is
    too large to be imported back. On a `completed` move, originals were
    not deleted; on a `completed` copy or move, selected objects were
    deleted before they were copied."""

    error_message: str | None = None

    expires_at: datetime | None = None
    """When a transit export's download window closes."""

    file_path: str | None = None
    """The path of the archive file"""

    file_size: int | None = None
    """The size of the archive file"""

    objects_total: int | None = None
    """The objects the running attempt will write, once its listing is done."""

    prefix: str | None = None
    """If the operation is an import, the prefix to add to all files when extracting the archive
    If the operation is an export, the prefix to filter which files to include in the export (only files matching this prefix will be exported)"""

    selection: ArchiveSelection | None = None

    transfer: BucketTransfer | None = None
