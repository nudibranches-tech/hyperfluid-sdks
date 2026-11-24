# this file is @generated
import typing as t

from ..serialization import StrEnum


class ServiceAccountCredentialsAction(StrEnum):
    """How a service account's credentials left the console."""

    DOWNLOAD = "download"
    ROTATE = "rotate"


ServiceAccountCredentialsActionLiteral: t.TypeAlias = t.Literal["download", "rotate"]
"""The values of :class:`ServiceAccountCredentialsAction`, which arguments take as plain strings too."""
