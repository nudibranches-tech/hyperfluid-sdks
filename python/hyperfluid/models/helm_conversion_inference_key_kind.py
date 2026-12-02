# this file is @generated
import typing as t

from ..serialization import StrEnum


class HelmConversionInferenceKeyKind(StrEnum):
    """What an inference-key secret holds. The key proxy picks the upstream
    header from it (`x-api-key` for an Anthropic API key, `Authorization:
    Bearer` plus the OAuth beta header for a Claude subscription token, bearer
    for OpenRouter), so the kind is declared, never sniffed from the value."""

    ANTHROPIC_API_KEY = "anthropicApiKey"
    CLAUDE_OAUTH_TOKEN = "claudeOauthToken"
    OPEN_ROUTER_KEY = "openRouterKey"


HelmConversionInferenceKeyKindLiteral: t.TypeAlias = t.Literal[
    "anthropicApiKey", "claudeOauthToken", "openRouterKey"
]
"""The values of :class:`HelmConversionInferenceKeyKind`, which arguments take as plain strings too."""
