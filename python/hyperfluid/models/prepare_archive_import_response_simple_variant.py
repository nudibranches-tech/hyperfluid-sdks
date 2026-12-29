# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PrepareArchiveImportResponseSimpleVariant(BaseModel):
    """Simple single PUT upload for files below the multipart threshold."""

    file_path: str

    upload_type: t.Literal["simple"] = "simple"

    upload_url: str

    bucket: str | None = None
    """The explicit staging bucket; absent for a transit upload."""

    upload_operation_id: UUID | None = None
    """The transit upload reservation `archive-import` names."""
