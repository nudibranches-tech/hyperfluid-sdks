# this file is @generated
import typing as t

from ..serialization import StrEnum


class SftpExposure(StrEnum):
    """Where an organization's SFTP front is reachable from."""

    NONE = "none"
    TCP_ROUTE = "tcp_route"


SftpExposureLiteral: t.TypeAlias = t.Literal["none", "tcp_route"]
"""The values of :class:`SftpExposure`, which arguments take as plain strings too."""
