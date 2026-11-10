# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .classification_config import ClassificationConfig, ClassificationConfigParam
    from .decide_step_config import DecideStepConfig, DecideStepConfigParam
    from .file_sorter_source_config import (
        FileSorterSourceConfig,
        FileSorterSourceConfigParam,
    )
    from .metadata_storage_config import (
        MetadataStorageConfig,
        MetadataStorageConfigParam,
    )
    from .ocr_provider_config import OcrProviderConfig, OcrProviderConfigParam
    from .pipeline_metadata import PipelineMetadata, PipelineMetadataParam
    from .pipeline_type import PipelineType, PipelineTypeLiteral


@dataclasses.dataclass(kw_only=True)
class CreatePipelineRequestV2TrinoVariant(BaseModel):
    """Trino-based pipelines: Markitdown, HephaistosPdfeed, Labelizer"""

    metadata_storage: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    pipeline_type: PipelineType | PipelineTypeLiteral

    source: FileSorterSourceConfig | FileSorterSourceConfigParam

    type: t.Literal["trino"] = "trino"

    classification: ClassificationConfig | ClassificationConfigParam | None | Unset = (
        UNSET
    )

    decision: DecideStepConfig | DecideStepConfigParam | None | Unset = UNSET

    ocr_provider: OcrProviderConfig | OcrProviderConfigParam | None | Unset = UNSET

    split_by_page: bool | None = None
    """When true, adds a PageSplitter step after OCR to split documents by page markers.
    The split pages are written to a table named `{table_name}_split_pages` in the same schema."""


class _CreatePipelineRequestV2TrinoVariantParamRequired(t.TypedDict):
    metadata_storage: MetadataStorageConfig | MetadataStorageConfigParam

    pipeline: PipelineMetadata | PipelineMetadataParam

    pipeline_type: PipelineType | PipelineTypeLiteral

    source: FileSorterSourceConfig | FileSorterSourceConfigParam

    type: t.Literal["trino"]


class CreatePipelineRequestV2TrinoVariantParam(
    _CreatePipelineRequestV2TrinoVariantParamRequired, total=False
):
    """The JSON of :class:`CreatePipelineRequestV2TrinoVariant` as a dict, keyed by its JSON names: methods take either."""

    classification: ClassificationConfig | ClassificationConfigParam | None

    decision: DecideStepConfig | DecideStepConfigParam | None

    ocr_provider: OcrProviderConfig | OcrProviderConfigParam | None

    split_by_page: bool
    """When true, adds a PageSplitter step after OCR to split documents by page markers.
    The split pages are written to a table named `{table_name}_split_pages` in the same schema."""
