# this file is @generated
import typing as t

from ..serialization import StrEnum


class DecisionRunner(StrEnum):
    """vLLM runner for a decision serving."""

    GENERATE = "generate"
    POOLING = "pooling"


DecisionRunnerLiteral: t.TypeAlias = t.Literal["generate", "pooling"]
"""The values of :class:`DecisionRunner`, which arguments take as plain strings too."""
