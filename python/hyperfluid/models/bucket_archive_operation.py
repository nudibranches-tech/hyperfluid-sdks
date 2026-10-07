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
    from .deduping_strategy import DedupingStrategy


@dataclasses.dataclass(kw_only=True)
class BucketArchiveOperation(BaseModel):
    """The `BucketArchiveOperation` object."""

    bucket_name: str
    """The bucket the operation acts on: export source / import target."""

    created_at: datetime

    destination_bucket_name: str
    """The staging bucket holding the archive object: export destination / import source."""

    file_name: str
    """The name of the archive file"""

    file_type: ArchiveFileType

    harbor_id: UUID
    """The Harbor owning both the operated bucket and the staging bucket."""

    id: UUID

    operation_type: ArchiveOperationType

    organization_id: UUID

    status: ArchiveOperationStatus

    strip_prefix: bool
    """Whether to strip the prefix from file paths when creating the archive (export only)"""

    updated_at: datetime

    deduping_strategy: DedupingStrategy | None = None

    error_message: str | None = None

    file_path: str | None = None
    """The path of the archive file"""

    file_size: int | None = None
    """The size of the archive file"""

    prefix: str | None = None
    """If the operation is an import, the prefix to add to all files when extracting the archive
    If the operation is an export, the prefix to filter which files to include in the export (only files matching this prefix will be exported)"""
