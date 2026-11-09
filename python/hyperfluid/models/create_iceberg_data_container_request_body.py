# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateIcebergDataContainerRequestBody(BaseModel):
    """The `CreateIcebergDataContainerRequestBody` object."""

    data_dock_id: UUID

    name: str
    """Becomes the `metadata.name` of the `TrinoCatalog` CR and the Trino
    catalog name: lowercase letters, digits and `-`, starting and ending
    with a letter or digit (e.g. `open-data-catalog`)."""

    s3_bucket: str


class CreateIcebergDataContainerRequestBodyParam(t.TypedDict):
    """The JSON of :class:`CreateIcebergDataContainerRequestBody` as a dict, keyed by its JSON names: methods take either."""

    data_dock_id: UUID

    name: str
    """Becomes the `metadata.name` of the `TrinoCatalog` CR and the Trino
    catalog name: lowercase letters, digits and `-`, starting and ending
    with a letter or digit (e.g. `open-data-catalog`)."""

    s3_bucket: str
