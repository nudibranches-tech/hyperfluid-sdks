# this file is @generated
import typing as t

from ..serialization import StrEnum


class SftpClientAddress(StrEnum):
    """How the client address reaches the zone's SFTP front, as the platform published it
    (`OrgStorage.status.sftpClientAddress`). Source restrictions work under `preserved` and
    `proxy_protocol`; under `untrusted`, every login of a source-restricted account is refused."""

    PRESERVED = "preserved"
    PROXY_PROTOCOL = "proxy_protocol"
    UNTRUSTED = "untrusted"


SftpClientAddressLiteral: t.TypeAlias = t.Literal[
    "preserved", "proxy_protocol", "untrusted"
]
"""The values of :class:`SftpClientAddress`, which arguments take as plain strings too."""
