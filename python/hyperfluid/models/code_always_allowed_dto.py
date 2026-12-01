# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodeAlwaysAllowedDto(StrEnum):
    """What the sandbox reaches whatever its profile says."""

    AI_GATEWAY = "ai_gateway"
    PLATFORM_API = "platform_api"
    GIT_HOST = "git_host"


CodeAlwaysAllowedDtoLiteral: t.TypeAlias = t.Literal[
    "ai_gateway", "platform_api", "git_host"
]
"""The values of :class:`CodeAlwaysAllowedDto`, which arguments take as plain strings too."""
