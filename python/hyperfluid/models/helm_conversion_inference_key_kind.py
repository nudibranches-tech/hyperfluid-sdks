# this file is @generated
import typing as t

from ..serialization import StrEnum


class HelmConversionInferenceKeyKind(StrEnum):
    """Where a run's model comes from: an OpenRouter key, sent as a bearer token
    by the key proxy, or a model the organization serves on Hyperfluid, reached
    through its LLM gateway with a key minted for the run. The kind is
    declared, never sniffed from the value.

    The two Anthropic kinds served the retired `claudeCode` engine. Like it,
    they are read and never written: settings naming one are refused, and a
    CR or a row an earlier release stored still parses."""

    OPEN_ROUTER_KEY = "openRouterKey"
    HYPERFLUID_MODEL = "hyperfluidModel"


HelmConversionInferenceKeyKindLiteral: t.TypeAlias = t.Literal[
    "openRouterKey", "hyperfluidModel"
]
"""The values of :class:`HelmConversionInferenceKeyKind`, which arguments take as plain strings too."""
