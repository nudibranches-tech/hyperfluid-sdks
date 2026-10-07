# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .secret_ref import SecretRef


@dataclasses.dataclass(kw_only=True)
class OcrProviderConfigLocalVariant(BaseModel):
    """Use a local vLLM OCR model (e.g. DeepSeek-OCR on GPU)"""

    type: t.Literal["local"] = "local"

    url: str

    api_key: str | None | Unset = UNSET

    api_key_secret: SecretRef | None | Unset = UNSET

    model: str | None | Unset = UNSET

    text_layer_fastpath: bool | None | Unset = UNSET
    """When true, extract the embedded PDF text layer per page and skip OCR
    for pages that already have enough text. Opt-in; defaults to false."""
