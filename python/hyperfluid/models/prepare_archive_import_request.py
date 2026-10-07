# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PrepareArchiveImportRequest(BaseModel):
    """The `PrepareArchiveImportRequest` object."""

    destination_bucket_name: str
    """Staging bucket the archive object is uploaded to (same Harbor)."""

    destination_file_name: str
    """The name of the archive file."""

    file_size: int
    """The size of the file in bytes — determines the upload strategy."""

    destination_file_path: str | None | Unset = UNSET
    """Optional path prefix within the staging bucket."""
