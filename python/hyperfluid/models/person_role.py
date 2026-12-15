# this file is @generated
import typing as t

from ..serialization import StrEnum


class PersonRole(StrEnum):
    """A role a person holds on a product."""

    OWNER_TEAM = "owner_team"
    TECHNICAL_TEAM = "technical_team"


PersonRoleLiteral: t.TypeAlias = t.Literal["owner_team", "technical_team"]
"""The values of :class:`PersonRole`, which arguments take as plain strings too."""
