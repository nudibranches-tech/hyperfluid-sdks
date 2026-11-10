# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .classification_config import ClassificationConfig
    from .decide_step_config import DecideStepConfig
    from .file_sorter_source_config import FileSorterSourceConfig
    from .metadata_storage_config import MetadataStorageConfig
    from .ocr_provider_config import OcrProviderConfig
    from .pipeline_metadata import PipelineMetadata
    from .pipeline_type import PipelineType


@dataclasses.dataclass(kw_only=True)
class CreateTrinoPipelineRequest(BaseModel):
    """Trino-based pipeline request (Markitdown, HephaistosPdfeed, Labelizer, Omnifeed)"""

    metadata_storage: MetadataStorageConfig

    pipeline: PipelineMetadata

    pipeline_type: PipelineType

    source: FileSorterSourceConfig

    classification: ClassificationConfig | None = None

    decision: DecideStepConfig | None = None

    ocr_provider: OcrProviderConfig | None = None

    split_by_page: bool | None = None
    """When true, adds a PageSplitter step after OCR to split documents by page markers.
    The split pages are written to a table named `{table_name}_split_pages` in the same schema."""
