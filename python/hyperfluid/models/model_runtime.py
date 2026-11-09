# this file is @generated
import typing as t

from ..serialization import StrEnum


class ModelRuntime(StrEnum):
    """Runtime engine for serving the model."""

    VLLM = "vllm"
    TGI = "tgi"
    EXTERNAL = "external"
    ENCODER = "encoder"


ModelRuntimeLiteral: t.TypeAlias = t.Literal["vllm", "tgi", "external", "encoder"]
"""The values of :class:`ModelRuntime`, which arguments take as plain strings too."""
