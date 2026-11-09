# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class OcrProviderConfigMistralVariant(BaseModel):
    """Use Mistral OCR API (api_key from ClassificationConfig.api_key)"""

    type: t.Literal["mistral"] = "mistral"


class OcrProviderConfigMistralVariantParam(t.TypedDict):
    """The JSON of :class:`OcrProviderConfigMistralVariant` as a dict, keyed by its JSON names: methods take either."""

    type: t.Literal["mistral"]
