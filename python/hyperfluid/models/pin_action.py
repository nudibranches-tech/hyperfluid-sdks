# this file is @generated
import typing as t

from ..serialization import StrEnum


class PinAction(StrEnum):
    """What a pin did to an environment: put a release on it, or Return it to an earlier one."""

    PUT = "put"
    RETURN = "return"


PinActionLiteral: t.TypeAlias = t.Literal["put", "return"]
"""The values of :class:`PinAction`, which arguments take as plain strings too."""
