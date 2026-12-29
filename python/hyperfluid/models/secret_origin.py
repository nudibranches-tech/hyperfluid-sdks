# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecretOrigin(StrEnum):
    """Who created a secret, as a list filter. Separates the credentials the platform creates for its
    services from the ones people add."""

    USER = "user"
    PLATFORM = "platform"


SecretOriginLiteral: t.TypeAlias = t.Literal["user", "platform"]
"""The values of :class:`SecretOrigin`, which arguments take as plain strings too."""
