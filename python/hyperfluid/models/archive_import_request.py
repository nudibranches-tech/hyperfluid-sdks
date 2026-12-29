# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .deduping_strategy import DedupingStrategy, DedupingStrategyParam


@dataclasses.dataclass(kw_only=True)
class ArchiveImportRequest(BaseModel):
    """The `ArchiveImportRequest` object."""

    file_path: str
    """Full path to the uploaded archive (from the prepare response)."""

    deduping_strategy: DedupingStrategy | DedupingStrategyParam | None | Unset = UNSET

    destination_bucket_name: str | None | Unset = UNSET
    """Staging bucket the archive was uploaded to (from prepare); absent for a
    transit upload."""

    prefix: str | None | Unset = UNSET
    """Optional prefix files are extracted under in the target bucket."""

    upload_operation_id: UUID | None | Unset = UNSET
    """The transit upload reservation prepare returned; required for transit."""


class _ArchiveImportRequestParamRequired(t.TypedDict):
    file_path: str
    """Full path to the uploaded archive (from the prepare response)."""


class ArchiveImportRequestParam(_ArchiveImportRequestParamRequired, total=False):
    """The JSON of :class:`ArchiveImportRequest` as a dict, keyed by its JSON names: methods take either."""

    deduping_strategy: DedupingStrategy | DedupingStrategyParam | None

    destination_bucket_name: str | None
    """Staging bucket the archive was uploaded to (from prepare); absent for a
    transit upload."""

    prefix: str | None
    """Optional prefix files are extracted under in the target bucket."""

    upload_operation_id: UUID | None
    """The transit upload reservation prepare returned; required for transit."""
