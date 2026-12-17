# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .metadata_storage_config import (
        MetadataStorageConfig,
        MetadataStorageConfigParam,
    )
    from .open_data_source_config import OpenDataSourceConfig, OpenDataSourceConfigParam


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestOpenDataVariant(BaseModel):
    """An open data import of a catalog dataset."""

    destination: MetadataStorageConfig

    source: OpenDataSourceConfig

    type: t.Literal["open_data"] = "open_data"

    schedule: str | None = None


class _UpdatePipelineConfigRequestOpenDataVariantParamRequired(t.TypedDict):
    destination: MetadataStorageConfig | MetadataStorageConfigParam

    source: OpenDataSourceConfig | OpenDataSourceConfigParam

    type: t.Literal["open_data"]


class UpdatePipelineConfigRequestOpenDataVariantParam(
    _UpdatePipelineConfigRequestOpenDataVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestOpenDataVariant` as a dict, keyed by its JSON names: methods take either."""

    schedule: str | None
