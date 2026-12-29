# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .archive_selection import ArchiveSelection, ArchiveSelectionParam


@dataclasses.dataclass(kw_only=True)
class ArchiveExportRequest(BaseModel):
    """The `ArchiveExportRequest` object."""

    destination_bucket_name: str | None | Unset = UNSET
    """Staging bucket the exported archive is written to (same Harbor).
    Absent: the environment's transit space."""

    destination_file_name: str | None | Unset = UNSET
    """Defaults to `<bucket_name>.zip`."""

    destination_file_path: str | None | Unset = UNSET
    """Path within an explicit staging bucket. Refused with transit."""

    prefix: str | None | Unset = UNSET
    """Prefix filtering which objects are included in the archive."""

    selection: ArchiveSelection | ArchiveSelectionParam | None | Unset = UNSET

    strip_prefix: bool | None | Unset = UNSET
    """Whether to strip the prefix from paths inside the archive."""


class ArchiveExportRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`ArchiveExportRequest` as a dict, keyed by its JSON names: methods take either."""

    destination_bucket_name: str | None
    """Staging bucket the exported archive is written to (same Harbor).
    Absent: the environment's transit space."""

    destination_file_name: str | None
    """Defaults to `<bucket_name>.zip`."""

    destination_file_path: str | None
    """Path within an explicit staging bucket. Refused with transit."""

    prefix: str | None
    """Prefix filtering which objects are included in the archive."""

    selection: ArchiveSelection | ArchiveSelectionParam | None

    strip_prefix: bool | None
    """Whether to strip the prefix from paths inside the archive."""
