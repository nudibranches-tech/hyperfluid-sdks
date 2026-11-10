# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .label import Label
    from .ocr_provider_config import OcrProviderConfig, OcrProviderConfigParam
    from .secret_ref import SecretRef, SecretRefParam


@dataclasses.dataclass(kw_only=True)
class ClassificationConfig(BaseModel):
    """Classification configuration for AI processing"""

    labels: list[Label]
    """Document classification labels (supports both static and dynamic labels)"""

    model_name: str
    """Model name (e.g., "mistral-large-latest")"""

    api_key: str | None = None
    """API key for the AI model (e.g., Mistral), as a literal.

    Optional since #3691: a caller may send `api_key_secret` instead, and
    exactly one of the two is required. It stays a plain string so every
    client written before the secret form keeps working unchanged."""

    api_key_secret: SecretRef | None = None

    max_content_chars: int | None = None
    """Hard cap on document content (in chars) sent to the LLM per request.
    Oversize content is reduced via map-reduce summarization. Uses the
    executor's library default (120_000) when absent.

    The cap is in characters while the model bounds its input in tokens, so
    the safe value depends on the corpus: dense text (OCR'd accounting
    tables, amounts, dates, accented French) costs more tokens per character
    than the default assumes, and the default then overflows the context
    window. Lower it for such a corpus; raise it for a wider-context model."""

    model_base_url: str | None = None
    """Base URL for the model API. Defaults to Mistral API when not set.
    Set to a vLLM/KServe endpoint for self-hosted models (e.g., "http://ministral-3-8b-rocm-predictor.kserve.svc.cluster.local/v1")."""

    ocr_provider: OcrProviderConfig | None = None


class _ClassificationConfigParamRequired(t.TypedDict):
    labels: list[Label]
    """Document classification labels (supports both static and dynamic labels)"""

    model_name: str
    """Model name (e.g., "mistral-large-latest")"""


class ClassificationConfigParam(_ClassificationConfigParamRequired, total=False):
    """The JSON of :class:`ClassificationConfig` as a dict, keyed by its JSON names: methods take either."""

    api_key: str | None
    """API key for the AI model (e.g., Mistral), as a literal.

    Optional since #3691: a caller may send `api_key_secret` instead, and
    exactly one of the two is required. It stays a plain string so every
    client written before the secret form keeps working unchanged."""

    api_key_secret: SecretRef | SecretRefParam | None

    max_content_chars: int | None
    """Hard cap on document content (in chars) sent to the LLM per request.
    Oversize content is reduced via map-reduce summarization. Uses the
    executor's library default (120_000) when absent.

    The cap is in characters while the model bounds its input in tokens, so
    the safe value depends on the corpus: dense text (OCR'd accounting
    tables, amounts, dates, accented French) costs more tokens per character
    than the default assumes, and the default then overflows the context
    window. Lower it for such a corpus; raise it for a wider-context model."""

    model_base_url: str | None
    """Base URL for the model API. Defaults to Mistral API when not set.
    Set to a vLLM/KServe endpoint for self-hosted models (e.g., "http://ministral-3-8b-rocm-predictor.kserve.svc.cluster.local/v1")."""

    ocr_provider: OcrProviderConfig | OcrProviderConfigParam | None
