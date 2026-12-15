# this file is @generated
import typing as t

from ..serialization import StrEnum


class YggResourceKind(StrEnum):
    """The values of `YggResourceKind`; others are kept as received."""

    POSTGRES = "postgres"
    BUCKET = "bucket"
    SECRET = "secret"
    MODEL = "model"


YggResourceKindLiteral: t.TypeAlias = t.Literal["postgres", "bucket", "secret", "model"]
"""The values of :class:`YggResourceKind`, which arguments take as plain strings too."""
