# this file is @generated
import typing as t

from ..serialization import StrEnum


class DashboardStatus(StrEnum):
    """Draft dashboards are visible to their author and org editors only;
    published ones to everyone with read access (issue #2952)."""

    DRAFT = "draft"
    PUBLISHED = "published"


DashboardStatusLiteral: t.TypeAlias = t.Literal["draft", "published"]
"""The values of :class:`DashboardStatus`, which arguments take as plain strings too."""
