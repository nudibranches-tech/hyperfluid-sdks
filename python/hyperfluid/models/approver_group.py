# this file is @generated
import typing as t

from ..serialization import StrEnum


class ApproverGroup(StrEnum):
    """Who would decide the request, as a label: never a name."""

    ENVIRONMENT_ADMINS = "environment_admins"
    ORGANIZATION_ADMINS = "organization_admins"
    PLATFORM_TEAM = "platform_team"


ApproverGroupLiteral: t.TypeAlias = t.Literal[
    "environment_admins", "organization_admins", "platform_team"
]
"""The values of :class:`ApproverGroup`, which arguments take as plain strings too."""
