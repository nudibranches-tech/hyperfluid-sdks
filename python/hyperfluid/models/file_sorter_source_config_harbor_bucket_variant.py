# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FileSorterSourceConfigHarborBucketVariant(BaseModel):
    """A bucket of the environment, by its name."""

    bucket_name: str
    """Name of the destination bucket (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the bucket"""

    type: t.Literal["harbor_bucket"] = "harbor_bucket"

    folder_prefix: str | None = None
    """Optional folder prefix within the bucket"""


class _FileSorterSourceConfigHarborBucketVariantParamRequired(t.TypedDict):
    bucket_name: str
    """Name of the destination bucket (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the bucket"""

    type: t.Literal["harbor_bucket"]


class FileSorterSourceConfigHarborBucketVariantParam(
    _FileSorterSourceConfigHarborBucketVariantParamRequired, total=False
):
    """The JSON of :class:`FileSorterSourceConfigHarborBucketVariant` as a dict, keyed by its JSON names: methods take either."""

    folder_prefix: str | None
    """Optional folder prefix within the bucket"""
