# this file is @generated
import typing as t

from ..serialization import StrEnum


class ScmCredentialChangeAction(StrEnum):
    """What was done to a workstation's git credential."""

    ROTATE = "rotate"
    REPLACE = "replace"
    REFRESH = "refresh"
    REMINT = "remint"
    RESTART = "restart"


ScmCredentialChangeActionLiteral: t.TypeAlias = t.Literal[
    "rotate", "replace", "refresh", "remint", "restart"
]
"""The values of :class:`ScmCredentialChangeAction`, which arguments take as plain strings too."""
