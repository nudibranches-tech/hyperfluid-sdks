# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ManagedPostgresqlImportUploadSimpleVariant(BaseModel):
    """One `PUT` of the whole file to `upload_url`."""

    upload_type: t.Literal["simple"] = "simple"

    upload_url: str
