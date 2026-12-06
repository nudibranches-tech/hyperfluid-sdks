# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decision_serving_config import DecisionServingConfig
    from .scheduling_policy import SchedulingPolicy


@dataclasses.dataclass(kw_only=True)
class ModelConfig(BaseModel):
    """Extra configuration for the model serving instance."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "extra_args": "extraArgs",
        "max_model_len": "maxModelLen",
        "scheduling_policy": "schedulingPolicy",
        "served_model_name": "servedModelName",
        "storage_uri": "storageUri",
    }

    decision: DecisionServingConfig | None = None

    extra_args: list[str] | None = None
    """Extra CLI arguments passed to the runtime"""

    image: str | None = None
    """Container image override (decision and transcription servings). Absent means the
    platform default, resolved at reconcile time and never written here,
    so an image bump reaches existing servings."""

    max_model_len: int | None = None
    """Maximum model context length (vLLM --max-model-len)"""

    scheduling_policy: SchedulingPolicy | None = None

    served_model_name: str | None = None
    """Served model name override"""

    storage_uri: str | None = None
    """Custom storage URI (e.g. s3:// or pvc://)"""
