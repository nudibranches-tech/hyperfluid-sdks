# this file is @generated
import typing as t

from ..serialization import StrEnum


class ConditionKind(StrEnum):
    """The values of `ConditionKind`; others are kept as received."""

    AUTHENTICATION_LEVEL = "authentication_level"
    AUTHORIZATION_ROLE = "authorization_role"
    USER_INTERACTION = "user_interaction"
    SYSTEM_CONFIGURATION = "system_configuration"
    NETWORK_ROUTING = "network_routing"
    ENVIRONMENTAL_DEPENDENCY = "environmental_dependency"
    DATA_STATE = "data_state"
    TIMING_DEPENDENCY = "timing_dependency"
    THIRD_PARTY_DEPENDENCY = "third_party_dependency"


ConditionKindLiteral: t.TypeAlias = t.Literal[
    "authentication_level",
    "authorization_role",
    "user_interaction",
    "system_configuration",
    "network_routing",
    "environmental_dependency",
    "data_state",
    "timing_dependency",
    "third_party_dependency",
]
"""The values of :class:`ConditionKind`, which arguments take as plain strings too."""
