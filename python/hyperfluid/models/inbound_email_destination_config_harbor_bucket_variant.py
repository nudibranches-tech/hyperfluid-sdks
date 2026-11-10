# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InboundEmailDestinationConfigHarborBucketVariant(BaseModel):
    """ADR-0008 path: resolve via Harbor-scoped HFBucket CRD."""

    bucket_name: str
    """HFBucket CRD name (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the bucket"""

    type: t.Literal["harbor_bucket"] = "harbor_bucket"

    destination_prefix: str | None = None
    """Optional prefix path within the destination bucket"""


class _InboundEmailDestinationConfigHarborBucketVariantParamRequired(t.TypedDict):
    bucket_name: str
    """HFBucket CRD name (must be Ready)"""

    harbor_id: UUID
    """Harbor UUID that owns the bucket"""

    type: t.Literal["harbor_bucket"]


class InboundEmailDestinationConfigHarborBucketVariantParam(
    _InboundEmailDestinationConfigHarborBucketVariantParamRequired, total=False
):
    """The JSON of :class:`InboundEmailDestinationConfigHarborBucketVariant` as a dict, keyed by its JSON names: methods take either."""

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""
