# this file is @generated
import typing as t

from ..serialization import StrEnum


class AiAgentMailModeDto(StrEnum):
    """How the mailbox is provisioned (ADR-0027 / PRD-006). `External` is the
    default: the create-agent payload predating this field (or one that omits
    `mode`) keeps today's bring-your-own behaviour."""

    EXTERNAL = "external"
    MANAGED = "managed"


AiAgentMailModeDtoLiteral: t.TypeAlias = t.Literal["external", "managed"]
"""The values of :class:`AiAgentMailModeDto`, which arguments take as plain strings too."""
