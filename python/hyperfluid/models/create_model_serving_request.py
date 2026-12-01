# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .decision_serving_config import (
        DecisionServingConfig,
        DecisionServingConfigParam,
    )
    from .model_runtime import ModelRuntime, ModelRuntimeLiteral
    from .model_type import ModelType, ModelTypeLiteral


@dataclasses.dataclass(kw_only=True)
class CreateModelServingRequest(BaseModel):
    """The `CreateModelServingRequest` object."""

    display_name: str
    """Human-readable display name"""

    model_id: str
    """Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct")"""

    model_type: ModelType | ModelTypeLiteral

    runtime: ModelRuntime | ModelRuntimeLiteral

    cpu: str | None | Unset = UNSET
    """CPU request as a Kubernetes quantity (e.g. "4" or "500m"). Absent
    requests 2 cores. A transcription model on CPU takes its thread count
    from it."""

    decision: DecisionServingConfig | DecisionServingConfigParam | None | Unset = UNSET

    gpu: int | None = None
    """GPU count"""

    max_model_len: int | None | Unset = UNSET
    """Maximum model context length (optional, for generation models)"""

    memory: str | None = None
    """Memory request (e.g. "8Gi")"""


class _CreateModelServingRequestParamRequired(t.TypedDict):
    display_name: str
    """Human-readable display name"""

    model_id: str
    """Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct")"""

    model_type: ModelType | ModelTypeLiteral

    runtime: ModelRuntime | ModelRuntimeLiteral


class CreateModelServingRequestParam(
    _CreateModelServingRequestParamRequired, total=False
):
    """The JSON of :class:`CreateModelServingRequest` as a dict, keyed by its JSON names: methods take either."""

    cpu: str | None
    """CPU request as a Kubernetes quantity (e.g. "4" or "500m"). Absent
    requests 2 cores. A transcription model on CPU takes its thread count
    from it."""

    decision: DecisionServingConfig | DecisionServingConfigParam | None

    gpu: int
    """GPU count"""

    max_model_len: int | None
    """Maximum model context length (optional, for generation models)"""

    memory: str
    """Memory request (e.g. "8Gi")"""
