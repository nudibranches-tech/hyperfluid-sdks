# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .deduping_strategy import DedupingStrategy, DedupingStrategyParam


@dataclasses.dataclass(kw_only=True)
class ArchiveImportRequest(BaseModel):
    """The `ArchiveImportRequest` object."""

    destination_bucket_name: str
    """Staging bucket the archive was uploaded to (from prepare)."""

    file_path: str
    """Full path to the uploaded archive (from the prepare response)."""

    deduping_strategy: DedupingStrategy | DedupingStrategyParam | None | Unset = UNSET

    prefix: str | None | Unset = UNSET
    """Optional prefix files are extracted under in the target bucket."""


class _ArchiveImportRequestParamRequired(t.TypedDict):
    destination_bucket_name: str
    """Staging bucket the archive was uploaded to (from prepare)."""

    file_path: str
    """Full path to the uploaded archive (from the prepare response)."""


class ArchiveImportRequestParam(_ArchiveImportRequestParamRequired, total=False):
    """The JSON of :class:`ArchiveImportRequest` as a dict, keyed by its JSON names: methods take either."""

    deduping_strategy: DedupingStrategy | DedupingStrategyParam | None

    prefix: str | None
    """Optional prefix files are extracted under in the target bucket."""
