# this file is @generated
import typing as t

from ..serialization import StrEnum


class EgressDestinationKindDto(StrEnum):
    """The values of `EgressDestinationKindDto`; others are kept as received."""

    FQDN = "fqdn"
    POD = "pod"
    IDENTITY = "identity"


EgressDestinationKindDtoLiteral: t.TypeAlias = t.Literal["fqdn", "pod", "identity"]
"""The values of :class:`EgressDestinationKindDto`, which arguments take as plain strings too."""
