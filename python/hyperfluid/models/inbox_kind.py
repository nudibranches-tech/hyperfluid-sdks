# this file is @generated
import typing as t

from ..serialization import StrEnum


class InboxKind(StrEnum):
    """What a row asks for. The three kinds of the Inbox's filters, and `act` for every other step a
    person takes (Submit, Put on Staging, Put live…)."""

    APPROVE = "approve"
    APPROVE_VERSION = "approve_version"
    SIGN_OFF = "sign_off"
    FAILING = "failing"
    ACT = "act"


InboxKindLiteral: t.TypeAlias = t.Literal[
    "approve", "approve_version", "sign_off", "failing", "act"
]
"""The values of :class:`InboxKind`, which arguments take as plain strings too."""
