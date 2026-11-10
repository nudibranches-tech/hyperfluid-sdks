# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .ocr_provider_config_local_variant import (
    OcrProviderConfigLocalVariant,
    OcrProviderConfigLocalVariantParam,
)
from .ocr_provider_config_mistral_variant import (
    OcrProviderConfigMistralVariant,
    OcrProviderConfigMistralVariantParam,
)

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

OcrProviderConfigParam: t.TypeAlias = (
    OcrProviderConfigMistralVariantParam | OcrProviderConfigLocalVariantParam
)
"""The JSON of a :data:`OcrProviderConfig` variant as a dict, its `type` naming it: methods take either."""
