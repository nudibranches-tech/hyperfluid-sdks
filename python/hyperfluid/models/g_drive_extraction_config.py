# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .g_drive_extraction_type import (
        GDriveExtractionType,
        GDriveExtractionTypeLiteral,
    )
    from .metadata_storage_config import (
        MetadataStorageConfig,
        MetadataStorageConfigParam,
    )
    from .ocr_provider_config import OcrProviderConfig, OcrProviderConfigParam
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class GDriveExtractionConfig(BaseModel):
    """Optional extraction step appended after the Copy step in a GDrive pipeline"""

    extraction_type: GDriveExtractionType

    metadata_storage: MetadataStorageConfig

    ocr_api_key: str | None = None
    """API key for Mistral OCR, as a literal. Required when `ocr_provider` is
    Mistral (the default) and `ocr_api_key_secret` is not set."""

    ocr_api_key_secret: SecretRef | None = None

    ocr_provider: OcrProviderConfig | None = None


class _GDriveExtractionConfigParamRequired(t.TypedDict):
    extraction_type: GDriveExtractionType | GDriveExtractionTypeLiteral

    metadata_storage: MetadataStorageConfig | MetadataStorageConfigParam


class GDriveExtractionConfigParam(_GDriveExtractionConfigParamRequired, total=False):
    """The JSON of :class:`GDriveExtractionConfig` as a dict, keyed by its JSON names: methods take either."""

    ocr_api_key: str | None
    """API key for Mistral OCR, as a literal. Required when `ocr_provider` is
    Mistral (the default) and `ocr_api_key_secret` is not set."""

    ocr_api_key_secret: SecretRef | SecretRefParam | None

    ocr_provider: OcrProviderConfig | OcrProviderConfigParam | None
