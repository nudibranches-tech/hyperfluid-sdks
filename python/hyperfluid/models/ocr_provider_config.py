# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .ocr_provider_config_local_variant import OcrProviderConfigLocalVariant
from .ocr_provider_config_mistral_variant import OcrProviderConfigMistralVariant

OcrProviderConfig: t.TypeAlias = t.Annotated[
    OcrProviderConfigMistralVariant | OcrProviderConfigLocalVariant | UnknownVariant,
    Discriminator(
        "type",
        {
            "mistral": OcrProviderConfigMistralVariant,
            "local": OcrProviderConfigLocalVariant,
        },
    ),
]
"""OCR provider configuration for PDF processing

Told apart by `type`; a variant this SDK version does not know is an `UnknownVariant`."""
