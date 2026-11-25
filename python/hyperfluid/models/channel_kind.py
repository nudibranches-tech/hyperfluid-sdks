# this file is @generated
import typing as t

from ..serialization import StrEnum


class ChannelKind(StrEnum):
    """Delivery kinds, all delivered end to end. The webhook kinds share one
    transport (an HTTPS POST to a capability URL) and differ only in payload
    shape, so they differ here only by the hosts their URL must be on."""

    EMAIL = "email"
    SLACK_WEBHOOK = "slack_webhook"
    DISCORD_WEBHOOK = "discord_webhook"
    TEAMS_WEBHOOK = "teams_webhook"
    MATRIX = "matrix"


ChannelKindLiteral: t.TypeAlias = t.Literal[
    "email", "slack_webhook", "discord_webhook", "teams_webhook", "matrix"
]
"""The values of :class:`ChannelKind`, which arguments take as plain strings too."""
