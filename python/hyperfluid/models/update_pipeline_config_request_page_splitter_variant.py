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


@dataclasses.dataclass(kw_only=True)
class UpdatePipelineConfigRequestPageSplitterVariant(BaseModel):
    """The `UpdatePipelineConfigRequestPageSplitterVariant` object."""

    destination: MetadataStorageConfig

    source: MetadataStorageConfig

    type: t.Literal["page_splitter"] = "page_splitter"

    max_duration_minutes: int | None = None

    schedule: str | None = None


class _UpdatePipelineConfigRequestPageSplitterVariantParamRequired(t.TypedDict):
    destination: MetadataStorageConfig | MetadataStorageConfigParam

    source: MetadataStorageConfig | MetadataStorageConfigParam

    type: t.Literal["page_splitter"]


class UpdatePipelineConfigRequestPageSplitterVariantParam(
    _UpdatePipelineConfigRequestPageSplitterVariantParamRequired, total=False
):
    """The JSON of :class:`UpdatePipelineConfigRequestPageSplitterVariant` as a dict, keyed by its JSON names: methods take either."""

    max_duration_minutes: int | None

    schedule: str | None
