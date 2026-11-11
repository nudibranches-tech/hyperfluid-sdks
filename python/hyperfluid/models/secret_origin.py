# this file is @generated
import typing as t

from ..serialization import StrEnum


class SecretOrigin(StrEnum):
    """Who created a secret, as a list filter. Separates the credentials the
    operator provisions for platform services (DBaaS users, Ceph keys, KV cache,
    mail accounts) from the ones people add, which `secret_type` cannot: both
    are `plaintext`."""

    USER = "user"
    PLATFORM = "platform"


SecretOriginLiteral: t.TypeAlias = t.Literal["user", "platform"]
"""The values of :class:`SecretOrigin`, which arguments take as plain strings too."""
