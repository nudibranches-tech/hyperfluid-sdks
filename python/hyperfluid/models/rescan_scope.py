# this file is @generated
import typing as t

from ..serialization import StrEnum


class RescanScope(StrEnum):
    """What an organization-scoped rescan may target. Every scope is bounded by
    the caller's organization."""

    DIGEST = "digest"
    WORKLOAD = "workload"
    ORGANIZATION = "organization"


RescanScopeLiteral: t.TypeAlias = t.Literal["digest", "workload", "organization"]
"""The values of :class:`RescanScope`, which arguments take as plain strings too."""
