# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScmPodState(StrEnum):
    """What the workstation's pod holds."""

    OK = "ok"
    PROPAGATING = "propagating"
    STALE = "stale"
    AUTH_FAILED = "auth_failed"
    UNREACHABLE = "unreachable"
    NO_HELPER = "no_helper"
    NO_TOKEN = "no_token"
    NOT_RUNNING = "not_running"
    ORIGIN_MISMATCH = "origin_mismatch"
    UNKNOWN = "unknown"


ScmPodStateLiteral: t.TypeAlias = t.Literal[
    "ok",
    "propagating",
    "stale",
    "auth_failed",
    "unreachable",
    "no_helper",
    "no_token",
    "not_running",
    "origin_mismatch",
    "unknown",
]
"""The values of :class:`ScmPodState`, which arguments take as plain strings too."""
