# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CopyS3SourceConfigDataContainerVariant(BaseModel):
    """Legacy path: resolve via DataContainerBucket UUID."""

    data_container_id: UUID
    """Data Container ID for the source S3 bucket (DataDock is resolved automatically)"""

    type: t.Literal["data_container"] = "data_container"

    source_prefix: str | None = None
    """Optional prefix to filter source files (stripped during copy)"""


class _CopyS3SourceConfigDataContainerVariantParamRequired(t.TypedDict):
    data_container_id: UUID
    """Data Container ID for the source S3 bucket (DataDock is resolved automatically)"""

    type: t.Literal["data_container"]


class CopyS3SourceConfigDataContainerVariantParam(
    _CopyS3SourceConfigDataContainerVariantParamRequired, total=False
):
    """The JSON of :class:`CopyS3SourceConfigDataContainerVariant` as a dict, keyed by its JSON names: methods take either."""

    source_prefix: str | None
    """Optional prefix to filter source files (stripped during copy)"""
