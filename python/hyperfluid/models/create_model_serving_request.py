# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .model_runtime import ModelRuntime
    from .model_type import ModelType


@dataclasses.dataclass(kw_only=True)
class CreateModelServingRequest(BaseModel):
    """The `CreateModelServingRequest` object."""

    display_name: str
    """Human-readable display name"""

    model_id: str
    """Model identifier (e.g. "meta-llama/Llama-3.1-8B-Instruct")"""

    model_type: ModelType

    runtime: ModelRuntime

    gpu: int | None = None
    """GPU count"""

    max_model_len: int | None | Unset = UNSET
    """Maximum model context length (optional, for generation models)"""

    memory: str | None = None
    """Memory request (e.g. "8Gi")"""
