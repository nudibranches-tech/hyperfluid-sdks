# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CopyS3SourceConfigHarborBucketVariant(BaseModel):
    """A bucket of the environment, by its name."""

    bucket_name: str
    """Name of the destination bucket (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the bucket"""

    type: t.Literal["harbor_bucket"] = "harbor_bucket"

    source_prefix: str | None = None
    """Optional prefix to filter source files (stripped during copy)"""


class _CopyS3SourceConfigHarborBucketVariantParamRequired(t.TypedDict):
    bucket_name: str
    """Name of the destination bucket (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the bucket"""

    type: t.Literal["harbor_bucket"]


class CopyS3SourceConfigHarborBucketVariantParam(
    _CopyS3SourceConfigHarborBucketVariantParamRequired, total=False
):
    """The JSON of :class:`CopyS3SourceConfigHarborBucketVariant` as a dict, keyed by its JSON names: methods take either."""

    source_prefix: str | None
    """Optional prefix to filter source files (stripped during copy)"""
