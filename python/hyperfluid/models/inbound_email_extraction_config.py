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
    from .ocr_provider_config import OcrProviderConfig, OcrProviderConfigParam


@dataclasses.dataclass(kw_only=True)
class InboundEmailExtractionConfig(BaseModel):
    """Optional extraction step appended after landing attachments to S3 in an inbound email pipeline"""

    metadata_storage: MetadataStorageConfig

    ocr_api_key: str | None = None
    """API key for Mistral OCR. Required when ocr_provider is Mistral (the default)."""

    ocr_provider: OcrProviderConfig | None = None


class _InboundEmailExtractionConfigParamRequired(t.TypedDict):
    metadata_storage: MetadataStorageConfig | MetadataStorageConfigParam


class InboundEmailExtractionConfigParam(
    _InboundEmailExtractionConfigParamRequired, total=False
):
    """The JSON of :class:`InboundEmailExtractionConfig` as a dict, keyed by its JSON names: methods take either."""

    ocr_api_key: str | None
    """API key for Mistral OCR. Required when ocr_provider is Mistral (the default)."""

    ocr_provider: OcrProviderConfig | OcrProviderConfigParam | None
