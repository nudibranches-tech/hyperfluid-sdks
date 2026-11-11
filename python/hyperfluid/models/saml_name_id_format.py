# this file is @generated
import typing as t

from ..serialization import StrEnum


class SamlNameIdFormat(StrEnum):
    """The values of `SamlNameIdFormat`; others are kept as received."""

    PERSISTENT = "persistent"
    TRANSIENT = "transient"
    EMAIL_ADDRESS = "emailAddress"
    UNSPECIFIED = "unspecified"


SamlNameIdFormatLiteral: t.TypeAlias = t.Literal[
    "persistent", "transient", "emailAddress", "unspecified"
]
"""The values of :class:`SamlNameIdFormat`, which arguments take as plain strings too."""
