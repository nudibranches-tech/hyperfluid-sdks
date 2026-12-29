# this file is @generated
import typing as t

from ..serialization import StrEnum


class FlinkUpgradeModeDto(StrEnum):
    """The values of `FlinkUpgradeModeDto`; others are kept as received."""

    SAVEPOINT = "savepoint"
    LAST_STATE = "last_state"
    STATELESS = "stateless"


FlinkUpgradeModeDtoLiteral: t.TypeAlias = t.Literal[
    "savepoint", "last_state", "stateless"
]
"""The values of :class:`FlinkUpgradeModeDto`, which arguments take as plain strings too."""
