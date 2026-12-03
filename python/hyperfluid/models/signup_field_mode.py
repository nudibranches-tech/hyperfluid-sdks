# this file is @generated
import typing as t

from ..serialization import StrEnum


class SignupFieldMode(StrEnum):
    """How the signup form asks one of its optional fields."""

    REQUIRED = "required"
    OPTIONAL = "optional"
    HIDDEN = "hidden"


SignupFieldModeLiteral: t.TypeAlias = t.Literal["required", "optional", "hidden"]
"""The values of :class:`SignupFieldMode`, which arguments take as plain strings too."""
