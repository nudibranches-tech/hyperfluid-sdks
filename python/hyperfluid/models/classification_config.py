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
    """API key for the AI model (e.g., Mistral), as a literal."""

    api_key_secret: SecretRef | None = None

    max_content_chars: int | None = None
    """Hard cap on document content (in chars) sent to the LLM per request.
    Oversize content is reduced via map-reduce summarization. Uses the
    executor's library default (120_000) when absent."""

    model_base_url: str | None = None
    """Base URL for the model API. Defaults to Mistral API when not set. Set it to use a
    self-hosted model."""

    ocr_provider: OcrProviderConfig | None = None


class _ClassificationConfigParamRequired(t.TypedDict):
    labels: list[Label]
    """Document classification labels (supports both static and dynamic labels)"""

    model_name: str
    """Model name (e.g., "mistral-large-latest")"""


class ClassificationConfigParam(_ClassificationConfigParamRequired, total=False):
    """The JSON of :class:`ClassificationConfig` as a dict, keyed by its JSON names: methods take either."""

    api_key: str | None
    """API key for the AI model (e.g., Mistral), as a literal."""

    api_key_secret: SecretRef | SecretRefParam | None

    max_content_chars: int | None
    """Hard cap on document content (in chars) sent to the LLM per request.
    Oversize content is reduced via map-reduce summarization. Uses the
    executor's library default (120_000) when absent."""

    model_base_url: str | None
    """Base URL for the model API. Defaults to Mistral API when not set. Set it to use a
    self-hosted model."""

    ocr_provider: OcrProviderConfig | OcrProviderConfigParam | None
