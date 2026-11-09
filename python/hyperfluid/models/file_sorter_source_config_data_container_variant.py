# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class FileSorterSourceConfigDataContainerVariant(BaseModel):
    """Legacy path: resolve via DataContainerBucket UUID."""

    data_container_id: UUID
    """Data Container ID for the source bucket (DataDock is resolved automatically)"""

    type: t.Literal["data_container"] = "data_container"

    folder_prefix: str | None = None
    """Optional folder prefix within the bucket"""


class _FileSorterSourceConfigDataContainerVariantParamRequired(t.TypedDict):
    data_container_id: UUID
    """Data Container ID for the source bucket (DataDock is resolved automatically)"""

    type: t.Literal["data_container"]


class FileSorterSourceConfigDataContainerVariantParam(
    _FileSorterSourceConfigDataContainerVariantParamRequired, total=False
):
    """The JSON of :class:`FileSorterSourceConfigDataContainerVariant` as a dict, keyed by its JSON names: methods take either."""

    folder_prefix: str | None
    """Optional folder prefix within the bucket"""
