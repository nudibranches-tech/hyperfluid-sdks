# this file is @generated
import typing as t

from ..serialization import StrEnum


class CodePrincipalKindDto(StrEnum):
    """Who a session or a personal profile belongs to."""

    USER = "user"
    SERVICE_ACCOUNT = "service_account"


CodePrincipalKindDtoLiteral: t.TypeAlias = t.Literal["user", "service_account"]
"""The values of :class:`CodePrincipalKindDto`, which arguments take as plain strings too."""
