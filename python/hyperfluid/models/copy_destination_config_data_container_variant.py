# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CopyDestinationConfigDataContainerVariant(BaseModel):
    """Legacy path: resolve via DataContainerBucket UUID."""

    data_container_id: UUID
    """Data Container ID for the destination bucket (DataDock is resolved automatically)"""

    type: t.Literal["data_container"] = "data_container"

    destination_prefix: str | None = None
    """Optional prefix path within the destination bucket"""


class _CopyDestinationConfigDataContainerVariantParamRequired(t.TypedDict):
    data_container_id: UUID
    """Data Container ID for the destination bucket (DataDock is resolved automatically)"""

    type: t.Literal["data_container"]


class CopyDestinationConfigDataContainerVariantParam(
    _CopyDestinationConfigDataContainerVariantParamRequired, total=False
):
    """The JSON of :class:`CopyDestinationConfigDataContainerVariant` as a dict, keyed by its JSON names: methods take either."""

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""
