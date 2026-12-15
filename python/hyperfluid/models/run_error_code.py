# this file is @generated
import typing as t

from ..serialization import StrEnum


class RunErrorCode(StrEnum):
    """Why a run failed, as a code the console translates and a plain sentence."""

    WORKSTATION_UNAVAILABLE = "workstation_unavailable"
    NO_ROOM = "no_room"
    OWNER_LOST_ACCESS = "owner_lost_access"
    TURN_FAILED = "turn_failed"
    TIMEOUT = "timeout"
    NO_PUSH = "no_push"
    MODEL_AUTH_FAILED = "model_auth_failed"
    BUILDER_REPLACED = "builder_replaced"
    MODEL_PROVIDER_UNSUPPORTED = "model_provider_unsupported"


RunErrorCodeLiteral: t.TypeAlias = t.Literal[
    "workstation_unavailable",
    "no_room",
    "owner_lost_access",
    "turn_failed",
    "timeout",
    "no_push",
    "model_auth_failed",
    "builder_replaced",
    "model_provider_unsupported",
]
"""The values of :class:`RunErrorCode`, which arguments take as plain strings too."""
