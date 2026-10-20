# this file is @generated
import typing as t

from ..serialization import StrEnum


class DataAccessBaseline(StrEnum):
    """Table verbs every authenticated principal holds on a data dock without a grant. Only `all` is accepted on update; unset means `all`."""

    NONE = "none"
    DESCRIBE = "describe"
    SELECT = "select"
    ALL = "all"


DataAccessBaselineLiteral: t.TypeAlias = t.Literal["none", "describe", "select", "all"]
"""The values of :class:`DataAccessBaseline`, which arguments take as plain strings too."""
