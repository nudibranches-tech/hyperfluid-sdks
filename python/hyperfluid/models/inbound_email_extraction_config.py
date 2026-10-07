# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .metadata_storage_config import MetadataStorageConfig
    from .ocr_provider_config import OcrProviderConfig


@dataclasses.dataclass(kw_only=True)
class InboundEmailExtractionConfig(BaseModel):
    """Optional extraction step appended after landing attachments to S3 in an inbound email pipeline"""

    metadata_storage: MetadataStorageConfig

    ocr_api_key: str | None | Unset = UNSET
    """API key for Mistral OCR. Required when ocr_provider is Mistral (the default)."""

    ocr_provider: OcrProviderConfig | None | Unset = UNSET
