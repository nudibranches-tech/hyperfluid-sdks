# this file is @generated
import typing as t

from ..serialization import StrEnum


class InferenceProvider(StrEnum):
    """The inference providers a model can come from."""

    SAPIENCE = "sapience"
    OPENROUTER = "openrouter"
    CLAUDE = "claude"


InferenceProviderLiteral: t.TypeAlias = t.Literal["sapience", "openrouter", "claude"]
"""The values of :class:`InferenceProvider`, which arguments take as plain strings too."""
