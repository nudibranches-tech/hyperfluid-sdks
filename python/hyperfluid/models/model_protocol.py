# this file is @generated
import typing as t

from ..serialization import StrEnum


class ModelProtocol(StrEnum):
    """The wire protocol a serving actually speaks."""

    OPENAI = "openai"
    KSERVE_V2 = "kserve-v2"
    UNKNOWN = "unknown"


ModelProtocolLiteral: t.TypeAlias = t.Literal["openai", "kserve-v2", "unknown"]
"""The values of :class:`ModelProtocol`, which arguments take as plain strings too."""
