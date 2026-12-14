# this file is @generated
import typing as t

from ..serialization import StrEnum


class ProductRole(StrEnum):
    """A responsibility on a node (ADR-0060 D13.6). The defaults keep who answers today: the owner
    team holds every role but architect, which the steward team holds when there is one."""

    ANALYST = "analyst"
    ARCHITECT = "architect"
    DEVELOPER = "developer"
    TESTER = "tester"
    REVIEWER = "reviewer"
    RELEASE_MANAGER = "release_manager"
    OPS = "ops"


ProductRoleLiteral: t.TypeAlias = t.Literal[
    "analyst", "architect", "developer", "tester", "reviewer", "release_manager", "ops"
]
"""The values of :class:`ProductRole`, which arguments take as plain strings too."""
