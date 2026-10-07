# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .g_drive_extraction_type import GDriveExtractionType
    from .metadata_storage_config import MetadataStorageConfig
    from .ocr_provider_config import OcrProviderConfig
    from .secret_ref import SecretRef


@dataclasses.dataclass(kw_only=True)
class GDriveExtractionConfig(BaseModel):
    """Optional extraction step appended after the Copy step in a GDrive pipeline"""

    extraction_type: GDriveExtractionType

    metadata_storage: MetadataStorageConfig

    ocr_api_key: str | None | Unset = UNSET
    """API key for Mistral OCR, as a literal. Required when `ocr_provider` is
    Mistral (the default) and `ocr_api_key_secret` is not set."""

    ocr_api_key_secret: SecretRef | None | Unset = UNSET

    ocr_provider: OcrProviderConfig | None | Unset = UNSET
