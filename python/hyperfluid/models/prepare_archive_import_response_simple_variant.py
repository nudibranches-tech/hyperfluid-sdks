# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class PrepareArchiveImportResponseSimpleVariant(BaseModel):
    """Simple single PUT upload for files below the multipart threshold."""

    file_path: str

    upload_type: t.Literal["simple"] = "simple"

    upload_url: str
