# this file is @generated
import typing as t

from ..serialization import StrEnum


class HelmConversionEngine(StrEnum):
    """Who converts (plan README, V6). `claudeCode` is the Claude Code CLI behind
    the key proxy, `openCode` the opencode runner with an OpenRouter key.
    `local` is reserved: the console and the operator both refuse it in v1
    (`engine_not_available`)."""

    CLAUDE_CODE = "claudeCode"
    OPEN_CODE = "openCode"
    LOCAL = "local"


HelmConversionEngineLiteral: t.TypeAlias = t.Literal["claudeCode", "openCode", "local"]
"""The values of :class:`HelmConversionEngine`, which arguments take as plain strings too."""
