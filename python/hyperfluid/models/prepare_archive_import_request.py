# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class PrepareArchiveImportRequest(BaseModel):
    """The `PrepareArchiveImportRequest` object."""

    destination_file_name: str
    """The name of the archive file."""

    file_size: int
    """The size of the file in bytes — determines the upload strategy."""

    destination_bucket_name: str | None | Unset = UNSET
    """Staging bucket the archive object is uploaded to (same Harbor). Absent:
    the environment's transit space."""

    destination_file_path: str | None | Unset = UNSET
    """Optional path prefix within the staging bucket. Refused with transit."""


class _PrepareArchiveImportRequestParamRequired(t.TypedDict):
    destination_file_name: str
    """The name of the archive file."""

    file_size: int
    """The size of the file in bytes — determines the upload strategy."""


class PrepareArchiveImportRequestParam(
    _PrepareArchiveImportRequestParamRequired, total=False
):
    """The JSON of :class:`PrepareArchiveImportRequest` as a dict, keyed by its JSON names: methods take either."""

    destination_bucket_name: str | None
    """Staging bucket the archive object is uploaded to (same Harbor). Absent:
    the environment's transit space."""

    destination_file_path: str | None
    """Optional path prefix within the staging bucket. Refused with transit."""
