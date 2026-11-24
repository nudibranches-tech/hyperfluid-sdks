# this file is @generated
import typing as t

from ..serialization import StrEnum


class RedTeamProfile(StrEnum):
    """The run profile a requester chooses (`quick`, `standard`, `deep`). Also
    `RedTeamRun.spec.profile` ([`super::crd`]), hence `JsonSchema`."""

    QUICK = "quick"
    STANDARD = "standard"
    DEEP = "deep"


RedTeamProfileLiteral: t.TypeAlias = t.Literal["quick", "standard", "deep"]
"""The values of :class:`RedTeamProfile`, which arguments take as plain strings too."""
