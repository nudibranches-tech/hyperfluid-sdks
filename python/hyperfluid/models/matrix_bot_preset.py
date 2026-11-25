# this file is @generated
import typing as t

from ..serialization import StrEnum


class MatrixBotPreset(StrEnum):
    """The Matrix account kind: which homeserver rules apply to the bot."""

    TCHAP = "tchap"
    GENERIC = "generic"


MatrixBotPresetLiteral: t.TypeAlias = t.Literal["tchap", "generic"]
"""The values of :class:`MatrixBotPreset`, which arguments take as plain strings too."""
