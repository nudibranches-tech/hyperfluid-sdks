# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CopyDestinationConfigHarborBucketVariant(BaseModel):
    """A bucket of the environment, by its name."""

    bucket_name: str
    """Name of the destination bucket (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the bucket"""

    type: t.Literal["harbor_bucket"] = "harbor_bucket"

    destination_prefix: str | None = None
    """Optional prefix path within the destination bucket"""


class _CopyDestinationConfigHarborBucketVariantParamRequired(t.TypedDict):
    bucket_name: str
    """Name of the destination bucket (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the bucket"""

    type: t.Literal["harbor_bucket"]


class CopyDestinationConfigHarborBucketVariantParam(
    _CopyDestinationConfigHarborBucketVariantParamRequired, total=False
):
    """The JSON of :class:`CopyDestinationConfigHarborBucketVariant` as a dict, keyed by its JSON names: methods take either."""

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""
