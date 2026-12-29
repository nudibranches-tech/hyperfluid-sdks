# this file is @generated
import typing as t

from ..serialization import StrEnum


class VirtualDesktopChannelRulesOutcome(StrEnum):
    """What became of a channel rule change whose audit row was already written."""

    NOT_STORED = "not_stored"


VirtualDesktopChannelRulesOutcomeLiteral: t.TypeAlias = t.Literal["not_stored"]
"""The values of :class:`VirtualDesktopChannelRulesOutcome`, which arguments take as plain strings too."""
