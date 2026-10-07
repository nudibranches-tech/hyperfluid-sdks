# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OcrProviderConfigMistralVariant(BaseModel):
    """Use Mistral OCR API (api_key from ClassificationConfig.api_key)"""

    type: t.Literal["mistral"] = "mistral"
