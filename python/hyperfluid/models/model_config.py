# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ModelConfig(BaseModel):
    """Extra configuration for the model serving instance."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "extra_args": "extraArgs",
        "max_model_len": "maxModelLen",
        "served_model_name": "servedModelName",
        "storage_uri": "storageUri",
    }

    extra_args: list[str] | None = None
    """Extra CLI arguments passed to the runtime"""

    max_model_len: int | None = None
    """Maximum model context length (vLLM --max-model-len)"""

    served_model_name: str | None = None
    """Served model name override"""

    storage_uri: str | None = None
    """Custom storage URI (e.g. s3:// or pvc://)"""
