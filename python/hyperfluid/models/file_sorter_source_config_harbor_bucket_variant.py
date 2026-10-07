# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class FileSorterSourceConfigHarborBucketVariant(BaseModel):
    """ADR-0008 path: resolve via Harbor-scoped HFBucket CRD."""

    bucket_name: str
    """HFBucket CRD name (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the bucket"""

    type: t.Literal["harbor_bucket"] = "harbor_bucket"

    folder_prefix: str | None | Unset = UNSET
    """Optional folder prefix within the bucket"""
