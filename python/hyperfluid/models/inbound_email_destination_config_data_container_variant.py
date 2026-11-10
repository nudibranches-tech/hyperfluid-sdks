# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class InboundEmailDestinationConfigDataContainerVariant(BaseModel):
    """Legacy path: resolve via DataContainerBucket UUID."""

    data_container_id: UUID
    """Data Container ID for the destination bucket"""

    type: t.Literal["data_container"] = "data_container"

    destination_prefix: str | None = None
    """Optional prefix path within the destination bucket"""


class _InboundEmailDestinationConfigDataContainerVariantParamRequired(t.TypedDict):
    data_container_id: UUID
    """Data Container ID for the destination bucket"""

    type: t.Literal["data_container"]


class InboundEmailDestinationConfigDataContainerVariantParam(
    _InboundEmailDestinationConfigDataContainerVariantParamRequired, total=False
):
    """The JSON of :class:`InboundEmailDestinationConfigDataContainerVariant` as a dict, keyed by its JSON names: methods take either."""

    destination_prefix: str | None
    """Optional prefix path within the destination bucket"""
