# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class OcrProviderConfigLocalVariant(BaseModel):
    """Use a local vLLM OCR model (e.g. DeepSeek-OCR on GPU)"""

    type: t.Literal["local"] = "local"

    url: str

    api_key: str | None = None

    api_key_secret: SecretRef | None = None

    model: str | None = None

    text_layer_fastpath: bool | None = None
    """When true, extract the embedded PDF text layer per page and skip OCR
    for pages that already have enough text. Opt-in; defaults to false."""


class _OcrProviderConfigLocalVariantParamRequired(t.TypedDict):
    type: t.Literal["local"]

    url: str


class OcrProviderConfigLocalVariantParam(
    _OcrProviderConfigLocalVariantParamRequired, total=False
):
    """The JSON of :class:`OcrProviderConfigLocalVariant` as a dict, keyed by its JSON names: methods take either."""

    api_key: str | None

    api_key_secret: SecretRef | SecretRefParam | None

    model: str | None

    text_layer_fastpath: bool | None
    """When true, extract the embedded PDF text layer per page and skip OCR
    for pages that already have enough text. Opt-in; defaults to false."""
