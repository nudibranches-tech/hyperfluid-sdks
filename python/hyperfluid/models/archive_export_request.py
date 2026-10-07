# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class ArchiveExportRequest(BaseModel):
    """The `ArchiveExportRequest` object."""

    destination_bucket_name: str
    """Staging bucket the exported archive is written to (same Harbor)."""

    destination_file_name: str

    destination_file_path: str | None | Unset = UNSET

    prefix: str | None | Unset = UNSET
    """Prefix filtering which objects are included in the archive."""

    strip_prefix: bool | None | Unset = UNSET
    """Whether to strip the prefix from paths inside the archive."""
