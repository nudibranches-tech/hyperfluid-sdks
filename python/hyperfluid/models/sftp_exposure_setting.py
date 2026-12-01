# this file is @generated
import typing as t

from ..serialization import StrEnum


class SftpExposureSetting(StrEnum):
    """An SFTP exposure as the audit trail records it, spelled like the console's
    SFTP settings API (`none`, `tcp_route`), not like the CRD (`tcpRoute`)."""

    NONE = "none"
    TCP_ROUTE = "tcp_route"


SftpExposureSettingLiteral: t.TypeAlias = t.Literal["none", "tcp_route"]
"""The values of :class:`SftpExposureSetting`, which arguments take as plain strings too."""
